// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xjc implements View.OnClickListener {
    public final /* synthetic */ qkc a;

    public xjc(qkc qkcVar) {
        this.a = qkcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qkc qkcVar = this.a;
        if (qkcVar.Q) {
            el.g0(qkcVar, -qkcVar.a, null, qkcVar.e(), null, false, qkcVar.N, new ei1(this, (byte) 7), qkcVar.getResourceProvider());
            return;
        }
        qkcVar.getMessagesController().k(qkcVar.a, qkcVar.getUserConfig().f(), null, qkcVar, false, new nx4(qkcVar, (byte) 3), new sjc(qkcVar));
        j38.e().k(j38.R4, new Object[0]);
        qkcVar.a1(false);
    }
}
