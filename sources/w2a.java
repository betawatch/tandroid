// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w2a extends tv9 {
    public iy9 f;
    public final /* synthetic */ i3a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2a(i3a i3aVar, Context context, e53 e53Var) {
        super(context, 13.0f, e53Var);
        this.h = i3aVar;
    }

    @Override // tv9
    public final void a(String str) {
        iy9 iy9Var = this.f;
        if (iy9Var != null) {
            pm.r(iy9Var);
        }
        this.f = new iy9((Object) this, (Object) str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        iy9 iy9Var2 = this.f;
        if (isEmpty) {
            iy9Var2.run();
        } else {
            pm.i3(iy9Var2, 300L);
        }
        if (this.f != null) {
            i3a i3aVar = this.h;
            if (i3aVar.U) {
                return;
            }
            i3aVar.U = true;
            i3aVar.x.h0();
            i3aVar.y.g1(0, -i3aVar.r.getPaddingTop());
        }
    }
}
