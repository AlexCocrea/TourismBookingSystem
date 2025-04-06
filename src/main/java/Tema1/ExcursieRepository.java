package Tema1;

import java.sql.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ExcursieRepository implements IExcursieRepository {

    @Override
    public Optional<Excursie> findOne(Integer id) {
        String sql = "SELECT * FROM Excursii WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int excursieId = resultSet.getInt("id");
                String obiectiv = resultSet.getString("obiectiv");
                String firmaTransport = resultSet.getString("firmaTransport");
                LocalTime oraPlecare = resultSet.getTime("oraPlecare").toLocalTime();
                double pret = resultSet.getDouble("pret");
                int locuriDisponibile = resultSet.getInt("locuriDisponibile");

                Excursie excursie = new Excursie(excursieId, obiectiv, firmaTransport, oraPlecare, pret, locuriDisponibile);
                return Optional.of(excursie);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public Iterable<Excursie> findAll() {
        String sql = "SELECT * FROM Excursii";
        try (Connection connection = ConnectionManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            List<Excursie> excursii = new ArrayList<>();
            while (resultSet.next()) {
                int excursieId = resultSet.getInt("id");
                String obiectiv = resultSet.getString("obiectiv");
                String firmaTransport = resultSet.getString("firmaTransport");


                String oraPlecareString = resultSet.getString("oraPlecare");
                LocalTime oraPlecare = LocalTime.parse(oraPlecareString);

                double pret = resultSet.getDouble("pret");
                int locuriDisponibile = resultSet.getInt("locuriDisponibile");

                Excursie excursie = new Excursie(excursieId, obiectiv, firmaTransport, oraPlecare, pret, locuriDisponibile);
                excursii.add(excursie);
            }
            return excursii;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
    }


    @Override
    public Optional<Excursie> save(Excursie entity) {
        String sql = "INSERT INTO Excursii (obiectiv, firmaTransport, oraPlecare, pret, locuriDisponibile) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, entity.getObiectiv());
            statement.setString(2, entity.getFirmaTransport());
            statement.setTime(3, Time.valueOf(entity.getOraPlecare()));
            statement.setDouble(4, entity.getPret());
            statement.setInt(5, entity.getLocuriDisponibile());

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                return Optional.empty();
            } else {
                return Optional.of(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.of(entity);
    }

    @Override
    public Optional<Excursie> delete(Integer id) {
        String sql = "DELETE FROM Excursii WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                return Optional.empty();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public Optional<Excursie> update(Excursie entity) {
        String sql = "UPDATE Excursii SET obiectiv = ?, firmaTransport = ?, oraPlecare = ?, pret = ?, locuriDisponibile = ? WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, entity.getObiectiv());
            statement.setString(2, entity.getFirmaTransport());
            statement.setTime(3, Time.valueOf(entity.getOraPlecare()));
            statement.setDouble(4, entity.getPret());
            statement.setInt(5, entity.getLocuriDisponibile());
            statement.setInt(6, entity.getId());

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                return Optional.empty();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.of(entity);
    }

    @Override
    public void updateLocuriDisponibile(Excursie excursie) {
        String sql = "UPDATE Excursii SET locuriDisponibile = ? WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, excursie.getLocuriDisponibile());
            preparedStatement.setInt(2, excursie.getId());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows == 0) {
                System.out.println("Eroare: Excursie inexistenta.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    @Override
    public void adaugaRezervare(Integer excursieId, String numeClient, String telefon, int nrBilete) {
        String sql = "INSERT INTO Rezervari (excursieId, numeClient, telefon, nrBilete) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, excursieId);
            preparedStatement.setString(2, numeClient);
            preparedStatement.setString(3, telefon);
            preparedStatement.setInt(4, nrBilete);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Excursie findById(int id) {
        String sql = "SELECT * FROM Excursii WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new Excursie(
                        resultSet.getInt("id"),
                        resultSet.getString("obiectiv"),
                        resultSet.getString("firmaTransport"),
                        LocalTime.parse(resultSet.getString("oraPlecare"), DateTimeFormatter.ofPattern("HH:mm")),
                        resultSet.getDouble("pret"),
                        resultSet.getInt("locuriDisponibile")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
