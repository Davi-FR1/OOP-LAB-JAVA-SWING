package controledeprodutos;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;


public class ProdutoTableModel extends AbstractTableModel
{
    
    private final String[] colunas = {"Nome, Preço", "Categoria"};
    private final List<Produto> dados = new ArrayList<>();
    
    public void adicionar(Produto p)
    {
        dados.add(p);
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
       Produto p = dados.get(rowIndex);
        switch(columnIndex)
       {
           case 0: return p.getNome();
           case 1: return String.format("R$ %.2f", p.getPreco()).replaceFirst("\\.", ",");
           case 2: return p.getCategoria();
       }
        return null;
    }
 
    
    
    
}
