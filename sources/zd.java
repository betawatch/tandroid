// default package

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zd implements AdapterView.OnItemClickListener {
    public final /* synthetic */ de a;
    public final /* synthetic */ ae b;

    public zd(ae aeVar, de deVar) {
        this.b = aeVar;
        this.a = deVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ae aeVar = this.b;
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aeVar.m;
        de deVar = this.a;
        onClickListener.onClick(deVar.b, i);
        if (aeVar.b) {
            return;
        }
        deVar.b.dismiss();
    }
}
