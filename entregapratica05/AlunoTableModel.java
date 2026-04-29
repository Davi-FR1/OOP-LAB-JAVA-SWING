package entregapratica05;

import controledeprodutos.Produto;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class AlunoTableModel extends AbstractTableModel
{
 
    
    private final String[] colunas = {"Nome", "Parcial", "Final", "Média"};
    private final List<Aluno> dados = new ArrayList<>();
    
    public void adicionar(Aluno a)
    {
        dados.add(a);
        //Atualizar o JTable
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
       return dados.size();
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
       Aluno a = dados.get(rowIndex);
        switch(columnIndex)
       {
           case 0: return a.getNome();
           case 1: return String.format("%.2f", a.getNotaParcial()).replaceFirst("\\.", ",");
           case 2: return String.format("%.2f", a.getNotaFinal()).replaceFirst("\\.", ",");
           case 3: return String.format("%.2f", a.getNotaParcial() * 0.4 + a.getNotaFinal()* 0.6).replaceFirst("\\.", ",");

           
       }
        return null;
    }
 
    
    
}
