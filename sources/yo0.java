// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class yo0 extends qg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public yo0(Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.d.setTypeface(bm.o());
    }

    @Override // qg0
    public final boolean b() {
        return !(this instanceof zo0);
    }

    @Override // qg0
    public void d() {
        this.c.setLayoutParams(x2f.d(40, 40.0f, (fi6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = fi6.a0;
        this.d.setLayoutParams(x2f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = fi6.a0;
        this.e.setLayoutParams(x2f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(x2f.d(22, 22.0f, (fi6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
