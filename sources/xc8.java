// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xc8 implements ne8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ad8 d;

    public /* synthetic */ xc8(ad8 ad8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ad8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ne8
    public final void S() {
        byte b = this.a;
    }

    @Override // ne8
    public final void d0(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ad8 ad8Var = this.d;
        switch (b) {
            case 0:
                ad8Var.removeSelfFromStack();
                if (!z) {
                    ad8Var.f0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                ad8Var.removeSelfFromStack();
                if (!z) {
                    ad8Var.f0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // ne8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // ne8
    public final void w() {
        byte b = this.a;
    }

    @Override // ne8
    public final void y(Editable editable) {
        byte b = this.a;
        ad8 ad8Var = this.d;
        switch (b) {
            case 0:
                jw3 jw3Var = ad8Var.S;
                ad8Var.a = editable;
                jw3Var.setText(editable);
                break;
            default:
                jw3 jw3Var2 = ad8Var.S;
                ad8Var.a = editable;
                jw3Var2.setText(editable);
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
