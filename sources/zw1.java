// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zw1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ dka a;
    public final /* synthetic */ b7a b;

    public zw1(dka dkaVar, b7a b7aVar) {
        this.a = dkaVar;
        this.b = b7aVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        dka dkaVar = this.a;
        dkaVar.post(new jo1(this, dkaVar, this.b, (byte) 8));
    }
}
