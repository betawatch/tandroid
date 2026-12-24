// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zla extends iea {
    public aha f;
    public final /* synthetic */ mma h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zla(mma mmaVar, Context context, cb3 cb3Var) {
        super(context, 13.0f, cb3Var);
        this.h = mmaVar;
    }

    @Override // iea
    public final void a(String str) {
        aha ahaVar = this.f;
        if (ahaVar != null) {
            cn.r(ahaVar);
        }
        this.f = new aha(this, str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        aha ahaVar2 = this.f;
        if (isEmpty) {
            ahaVar2.run();
        } else {
            cn.h3(ahaVar2, 300L);
        }
        if (this.f != null) {
            mma mmaVar = this.h;
            if (mmaVar.U) {
                return;
            }
            mmaVar.U = true;
            mmaVar.x.E();
            mmaVar.y.g1(0, -mmaVar.r.getPaddingTop());
        }
    }
}
