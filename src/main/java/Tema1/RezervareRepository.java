package Tema1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RezervareRepository implements IRezervareRepository {

    public Iterable<Rezervare> findAll() {
        String sql = "SELECT * FROM Rezervari";
        try (Connection connection = ConnectionManager.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            List<Rezervare> rezervari = new ArrayList<>();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String numeClient = resultSet.getString("numeClient");
                String telefon = resultSet.getString("telefon");
                int nrBilete = resultSet.getInt("nrBilete");
                int idExcursie = resultSet.getInt("idExcursie");


                Excursie excursie = new ExcursieRepository().findOne(idExcursie).orElse(null);

                rezervari.add(new Rezervare(id, numeClient, telefon, nrBilete, excursie));
            }
            return rezervari;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public Optional<Rezervare> findOne(Integer id) {
        String sql = "SELECT * FROM Rezervari WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                String numeClient = resultSet.getString("numeClient");
                String telefon = resultSet.getString("telefon");
                int nrBilete = resultSet.getInt("nrBilete");
                int idExcursie = resultSet.getInt("idExcursie");


                Excursie excursie = new ExcursieRepository().findOne(idExcursie).orElse(null);

                return Optional.of(new Rezervare(id, numeClient, telefon, nrBilete, excursie));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public Optional<Rezervare> save(Rezervare entity) {
        String sql = "INSERT INTO Rezervari (numeClient, telefon, nrBilete, idExcursie) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, entity.getNumeClient());
            statement.setString(2, entity.getTelefon());
            statement.setInt(3, entity.getNrBilete());
            statement.setInt(4, entity.getExcursie().getId());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                ResultSet generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int id = generatedKeys.getInt(1);
                    return Optional.of(new Rezervare(id, entity.getNumeClient(), entity.getTelefon(), entity.getNrBilete(), entity.getExcursie()));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public Optional<Rezervare> delete(Integer id) {
        Optional<Rezervare> rezervare = findOne(id);
        if (rezervare.isEmpty()) return Optional.empty();

        String sql = "DELETE FROM Rezervari WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                return rezervare;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }


    public Optional<Rezervare> update(Rezervare entity) {
        String sql = "UPDATE Rezervari SET numeClient = ?, telefon = ?, nrBilete = ?, idExcursie = ? WHERE id = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, entity.getNumeClient());
            statement.setString(2, entity.getTelefon());
            statement.setInt(3, entity.getNrBilete());
            statement.setInt(4, entity.getExcursie().getId());
            statement.setInt(5, entity.getId());

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                return Optional.of(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    public Iterable<Rezervare> findByExcursieId(int idExcursie) {
        String sql = "SELECT * FROM Rezervari WHERE idExcursie = ?";
        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idExcursie);
            ResultSet resultSet = statement.executeQuery();

            List<Rezervare> rezervari = new ArrayList<>();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String numeClient = resultSet.getString("numeClient");
                String telefon = resultSet.getString("telefon");
                int nrBilete = resultSet.getInt("nrBilete");


                Excursie excursie = new ExcursieRepository().findOne(idExcursie).orElse(null);

                rezervari.add(new Rezervare(id, numeClient, telefon, nrBilete, excursie));
            }
            return rezervari;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}