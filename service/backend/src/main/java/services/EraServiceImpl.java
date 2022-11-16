package services;

import domain.Era;
import mapper.EraRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.EraRepository;

import java.util.List;

@Service
public class EraServiceImpl implements EraService {

    private static final String QUERY = "select * from era";

    @Autowired
    private EraRepository eraRepository;

    @Override
    public List<Era> getAllEra() {
        return eraRepository.findAllEra(QUERY, new EraRowMapper());
    }
}
