// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wed extends oed {
    public final WeakReference c;

    public wed(yed yedVar) {
        super((byte) 1);
        this.c = new WeakReference(yedVar);
    }

    @Override // oed
    public final void U(rgd rgdVar) {
        yed yedVar = (yed) this.c.get();
        if (yedVar == null) {
            return;
        }
        ued uedVar = new ued(this, yedVar, yedVar, rgdVar);
        zed zedVar = yedVar.a.e;
        zedVar.sendMessage(zedVar.obtainMessage(1, uedVar));
    }
}
