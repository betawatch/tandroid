// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xeg extends peg {
    public final WeakReference c;

    public xeg(zeg zegVar) {
        super((byte) 1);
        this.c = new WeakReference(zegVar);
    }

    @Override // peg
    public final void U(sgg sggVar) {
        zeg zegVar = (zeg) this.c.get();
        if (zegVar == null) {
            return;
        }
        veg vegVar = new veg(this, zegVar, zegVar, sggVar);
        afg afgVar = zegVar.a.e;
        afgVar.sendMessage(afgVar.obtainMessage(1, vegVar));
    }
}
