// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wa5 implements bq5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public mp5 d;
    public final long e;
    public final /* synthetic */ lb5 f;

    public wa5(lb5 lb5Var, long j) {
        this.f = lb5Var;
        this.e = j;
    }

    @Override // bq5
    public final void G(float f) {
        this.f.l1.O(this.d, f);
        a(f);
    }

    @Override // bq5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hl.d3(new ai1((bq5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        ua5 ua5Var = this.f.J1;
        if (ua5Var != null) {
            for (int i = 0; i < ua5Var.getChildCount(); i++) {
                View childAt = ua5Var.getChildAt(i);
                if (childAt instanceof be5) {
                    be5 be5Var = (be5) childAt;
                    if (be5Var.c()) {
                        xd5 xd5Var = be5Var.y;
                        xd5Var.setProgress(f);
                        if (f < 1.0f) {
                            hl.U3(xd5Var, true, 1.0f, true, true);
                        } else {
                            hl.U3(xd5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // bq5
    public final boolean f() {
        return true;
    }

    @Override // bq5
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override // bq5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // bq5
    public final boolean w() {
        return false;
    }

    @Override // bq5
    public final void S() {
    }

    @Override // bq5
    public final void N(boolean z, boolean z2) {
    }
}
