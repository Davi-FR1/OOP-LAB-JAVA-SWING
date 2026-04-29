package trabalhoparcial;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class EstacionamentoTabela extends AbstractTableModel
{
    
    private final String[] colunas = {"Placa", "Tipo de Vaga", "Serviços", "Valor Total"};
    private final List<Vaga> vagas = new ArrayList<>();
    
    public void adicionar(Vaga vg)
    {
        vagas.add(vg);
        //Atualizar o JTable
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
       return vagas.size();
    }

    @Override
    public int getColumnCount() {
      return colunas.length;
    }
    
    @Override
    public String getColumnName (int column)
    {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
       Vaga vg = vagas.get(rowIndex);
        switch(columnIndex)
       {
           case 0: return vg.getPlaca();
           case 1: return  vg.getClass().getSimpleName();
           case 2: return String.join(", ", vg.getServicos());
           case 3: return vg.calcularValor();

           
       }
        return null;
    }
 
    
    
}

