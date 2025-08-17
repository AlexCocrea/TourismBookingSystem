using System;
using System.Net;
using System.Net.Sockets;
using System.Text;
using System.Threading.Tasks;
using System.IO;
using System.Text.Json;

public class MyMessage
{
    public string Content { get; set; }
}

class Program
{
    const int PORT = 12346;

    static async Task Main()
    {
        TcpListener listener = new TcpListener(IPAddress.Loopback, PORT);
        listener.Start();
        Console.WriteLine($"Server pornit pe portul {PORT}");

        while (true)
        {
            TcpClient client = await listener.AcceptTcpClientAsync();
            Console.WriteLine("Client conectat");
            _ = HandleClient(client);
        }
    }

    static async Task HandleClient(TcpClient client)
    {
        using NetworkStream stream = client.GetStream();
        using StreamReader reader = new StreamReader(stream, Encoding.UTF8);
        using StreamWriter writer = new StreamWriter(stream, Encoding.UTF8) { AutoFlush = true };

        try
        {
            var options = new JsonSerializerOptions { PropertyNameCaseInsensitive = true };

            while (true)
            {
                string line = await reader.ReadLineAsync();

                if (string.IsNullOrWhiteSpace(line))
                    continue;

                var msg = JsonSerializer.Deserialize<MyMessage>(line, options);
                Console.WriteLine("Mesaj de la client: " + msg?.Content);

                var response = new MyMessage { Content = "Salut de la server C#" };
                string jsonResponse = JsonSerializer.Serialize(response);
                await writer.WriteLineAsync(jsonResponse);
            }

        }
        catch (Exception ex)
        {
            Console.WriteLine("Eroare client: " + ex.Message);
        }

        Console.WriteLine("Client deconectat");
        client.Close();
    }
}
