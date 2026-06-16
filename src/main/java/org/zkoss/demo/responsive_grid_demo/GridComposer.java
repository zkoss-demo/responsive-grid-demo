package org.zkoss.demo.responsive_grid_demo;

import java.util.List;

import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zul.Grid;
import org.zkoss.zul.ListModelList;

public class GridComposer extends SelectorComposer<Grid> {

	private static List<List<String>> modelData = ModelData.getModelData();
	private ListModelList model;
	
	@Override
	public void doAfterCompose(Grid comp) throws Exception {
		model = new ListModelList(ModelData.getModelData());
		comp.setModel(model);
		super.doAfterCompose(comp);
	}
	
}
