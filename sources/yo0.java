// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class yo0 extends qg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public yo0(Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.d.setTypeface(am.o());
    }

    @Override // qg0
    public final boolean b() {
        return !(this instanceof zo0);
    }

    @Override // qg0
    public void d() {
        this.c.setLayoutParams(b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = jh6.a0;
        this.d.setLayoutParams(b1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = jh6.a0;
        this.e.setLayoutParams(b1f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(b1f.d(22, 22.0f, (jh6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
