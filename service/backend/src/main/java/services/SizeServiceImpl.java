package services;

import domain.Size;
import mapper.SizeRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.SizeRepositoryImpl;

import java.util.List;

@Service
public class SizeServiceImpl implements SizeService {

    private static final String QUERY = "select * from size";
    @Autowired
    private SizeRepositoryImpl sizeRepository;

    @Override
    public List<Size> getAllSize() {
        return sizeRepository.findAllSize(QUERY, new SizeRowMapper());
    }
}
