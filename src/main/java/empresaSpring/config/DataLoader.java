package empresaSpring.config;

import empresaSpring.entities.Cargo;
import empresaSpring.entities.Colaborador;
import empresaSpring.entities.Setor;
import empresaSpring.repositories.CargoRepository;
import empresaSpring.repositories.ColaboradorRepository;
import empresaSpring.repositories.SetorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner seedDatabase(SetorRepository setorRepository,
                                   CargoRepository cargoRepository,
                                   ColaboradorRepository colaboradorRepository) {
        return args -> {
//seguir setores do exemplo, comercial administratio e financeiro prontos

            Setor comercial = new Setor();
            comercial.setNome("Comercial");
            comercial = setorRepository.save(comercial);

            Setor administrativo = new Setor();
            administrativo.setNome("Administrativo");
            administrativo = setorRepository.save(administrativo);

            Setor financeiro = new Setor();
            financeiro.setNome("Financeiro");
            financeiro = setorRepository.save(financeiro);

//NOMES IGUAIS AO EXEMPLO, CHECADOS NOMES E CARGOS (mudar nome? melhor nao)
            Cargo representanteComercial = new Cargo();
            representanteComercial.setNome("Representante Comercial");
            representanteComercial.setFuncao("Vendedor externo");
            representanteComercial.setSetor(comercial);
            representanteComercial = cargoRepository.save(representanteComercial);

            Cargo gerenteGeral = new Cargo();
            gerenteGeral.setNome("Gerente Geral");
            gerenteGeral.setFuncao("Gerencia equipe de todos os setores");
            gerenteGeral.setSetor(administrativo);
            gerenteGeral = cargoRepository.save(gerenteGeral);

            Cargo gerenteFinanceiro = new Cargo();
            gerenteFinanceiro.setNome("Gerente Financeiro");
            gerenteFinanceiro.setFuncao("Gerencia finanças da empresa");
            gerenteFinanceiro.setSetor(financeiro);
            gerenteFinanceiro = cargoRepository.save(gerenteFinanceiro);


            Colaborador c1 = new Colaborador();
            c1.setNome("João Freitas");
            c1.setCpf("235.541.486-58");
            c1.setDataNascimento(LocalDate.of(1987, 1, 26));
            c1.setCargo(representanteComercial);
            colaboradorRepository.save(c1);

            Colaborador c2 = new Colaborador();
            c2.setNome("Patrícia Almeida");
            c2.setCpf("147.963.258-05");
            c2.setDataNascimento(LocalDate.of(1983, 6, 14));
            c2.setCargo(gerenteGeral);
            colaboradorRepository.save(c2);

            Colaborador c3 = new Colaborador();
            c3.setNome("Suzane Gonçalves");
            c3.setCpf("596.254.002-90");
            c3.setDataNascimento(LocalDate.of(1992, 12, 28));
            c3.setCargo(gerenteFinanceiro);
            colaboradorRepository.save(c3);
        };
    }
}
//tudo checado igual as tabelas, verificar depois tmb