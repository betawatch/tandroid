// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zka extends ida {
    public yka f;
    public final /* synthetic */ mla h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zka(mla mlaVar, Context context, ab3 ab3Var) {
        super(context, 13.0f, ab3Var);
        this.h = mlaVar;
    }

    @Override // ida
    public final void a(String str) {
        yka ykaVar = this.f;
        if (ykaVar != null) {
            cn.r(ykaVar);
        }
        this.f = new yka((Object) this, (Object) str, (byte) 0);
        boolean isEmpty = TextUtils.isEmpty(str);
        yka ykaVar2 = this.f;
        if (isEmpty) {
            ykaVar2.run();
        } else {
            cn.h3(ykaVar2, 300L);
        }
        if (this.f != null) {
            mla mlaVar = this.h;
            if (mlaVar.U) {
                return;
            }
            mlaVar.U = true;
            mlaVar.x.E();
            mlaVar.y.g1(0, -mlaVar.r.getPaddingTop());
        }
    }
}
