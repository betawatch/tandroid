// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class wo0 extends qg0 {
    public static final /* synthetic */ int w = 0;
    public byte s;

    public wo0(Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.d.setTypeface(bm.o());
    }

    @Override // qg0
    public final boolean b() {
        return !(this instanceof xo0);
    }

    @Override // qg0
    public void d() {
        this.c.setLayoutParams(o6f.d(40, 40.0f, (wi6.a0 ? 5 : 3) | 16, 57.0f, 0.0f, 57.0f, 0.0f));
        boolean z = wi6.a0;
        this.d.setLayoutParams(o6f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 109.0f, 0.0f, z ? 109.0f : 20.0f, 0.0f));
        boolean z2 = wi6.a0;
        this.e.setLayoutParams(o6f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 109.0f, 0.0f, z2 ? 109.0f : 20.0f, 0.0f));
        this.f.setLayoutParams(o6f.d(22, 22.0f, (wi6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 15.0f, 0.0f));
    }

    public int getSelectedType() {
        return this.s;
    }
}
