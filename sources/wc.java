// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wc implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ad a;
    public final /* synthetic */ xc b;

    public wc(xc xcVar, ad adVar) {
        this.b = xcVar;
        this.a = adVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        xc xcVar = this.b;
        DialogInterface.OnClickListener onClickListener = xcVar.j;
        ad adVar = this.a;
        onClickListener.onClick(adVar.b, i);
        if (xcVar.l) {
            return;
        }
        adVar.b.dismiss();
    }
}
