package sn.esmt.gestionalumnis.service;

import sn.esmt.gestionalumnis.model.Alumni;

import java.util.List;
import java.util.Optional;

public interface  IAlumniService {
    Alumni newAlumni(Alumni alumni);
    List<Alumni> getAllAlumnis();
    Optional<Alumni> getAlumni(int id);
    Alumni updateAlumni(int id, Alumni alumni);
    void deleteAlumni(int id);
}
