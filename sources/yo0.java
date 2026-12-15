// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class yo0 extends qg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public yo0(Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.d.setTypeface(bm.o());
    }

    @Override // qg0
    public final boolean b() {
        return !(this instanceof zo0);
    }

    @Override // qg0
    public void d() {
        this.c.setLayoutParams(h3f.d(40, 40.0f, (hi6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = hi6.a0;
        this.d.setLayoutParams(h3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = hi6.a0;
        this.e.setLayoutParams(h3f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(h3f.d(22, 22.0f, (hi6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
