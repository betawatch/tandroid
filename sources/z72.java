// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class z72 implements p32 {
    public final /* synthetic */ s12 a;
    public final /* synthetic */ b82 b;

    public z72(b82 b82Var, s12 s12Var) {
        this.b = b82Var;
        this.a = s12Var;
    }

    @Override // p32
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        xk9 xk9Var = this.b.r;
        if (!arrayList.isEmpty()) {
            xk9Var.a2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            y57 y57Var = (y57) arrayList3.get(0);
            xk9Var.getClass();
            if (y57Var != null && y57Var.F0() != null) {
                TLRPC.Document F0 = y57Var.F0();
                TLRPC.Message message = y57Var.k;
                xk9Var.b2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.a(true);
    }

    @Override // p32
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.b.Z1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // p32
    public final void R() {
    }

    @Override // p32
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
