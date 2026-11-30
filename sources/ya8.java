// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ya8 implements oc8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ bb8 d;

    public /* synthetic */ ya8(bb8 bb8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = bb8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // oc8
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override // oc8
    public final void k() {
        byte b = this.a;
    }

    @Override // oc8
    public final void l(Editable editable) {
        byte b = this.a;
        bb8 bb8Var = this.d;
        switch (b) {
            case 0:
                vu3 vu3Var = bb8Var.P;
                bb8Var.a = editable;
                vu3Var.setText(editable);
                break;
            default:
                vu3 vu3Var2 = bb8Var.P;
                bb8Var.a = editable;
                vu3Var2.setText(editable);
                break;
        }
    }

    @Override // oc8
    public final void p() {
        byte b = this.a;
    }

    @Override // oc8
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        bb8 bb8Var = this.d;
        switch (b) {
            case 0:
                bb8Var.removeSelfFromStack();
                if (!z) {
                    bb8Var.Z(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                bb8Var.removeSelfFromStack();
                if (!z) {
                    bb8Var.Z(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
