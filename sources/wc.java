// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
