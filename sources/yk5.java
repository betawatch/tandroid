// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yk5 implements b06 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public mz5 d;
    public final long e;
    public final /* synthetic */ nl5 f;

    public yk5(nl5 nl5Var, long j) {
        this.f = nl5Var;
        this.e = j;
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // b06
    public final void L(float f) {
        this.f.k1.O(this.d, f);
        a(f);
    }

    public final void a(float f) {
        this.a = f;
        wk5 wk5Var = this.f.I1;
        if (wk5Var != null) {
            for (int i = 0; i < wk5Var.getChildCount(); i++) {
                View childAt = wk5Var.getChildAt(i);
                if (childAt instanceof bo5) {
                    bo5 bo5Var = (bo5) childAt;
                    if (bo5Var.c()) {
                        xn5 xn5Var = bo5Var.y;
                        xn5Var.setProgress(f);
                        if (f < 1.0f) {
                            an.Y3(xn5Var, true, 1.0f, true, true);
                        } else {
                            an.Y3(xn5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize));
    }

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // b06
    public final void a0() {
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
    }
}
