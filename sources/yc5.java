// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yc5 implements as5 {
    public float a;
    public TLRPC.FileLocation b;
    public TLRPC.FileLocation c;
    public lr5 d;
    public final long e;
    public final /* synthetic */ nd5 f;

    public yc5(nd5 nd5Var, long j) {
        this.f = nd5Var;
        this.e = j;
    }

    @Override // as5
    public final void I(float f) {
        this.f.h1.O(this.d, f);
        a(f);
    }

    @Override // as5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1((as5) this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 3));
    }

    public final void a(float f) {
        this.a = f;
        vc5 vc5Var = this.f.F1;
        if (vc5Var != null) {
            for (int i = 0; i < vc5Var.getChildCount(); i++) {
                View childAt = vc5Var.getChildAt(i);
                if (childAt instanceof cg5) {
                    cg5 cg5Var = (cg5) childAt;
                    if (cg5Var.c()) {
                        yf5 yf5Var = cg5Var.y;
                        yf5Var.setProgress(f);
                        if (f < 1.0f) {
                            pl.V3(yf5Var, true, 1.0f, true, true);
                        } else {
                            pl.V3(yf5Var, false, 1.0f, true, true);
                        }
                    }
                }
            }
        }
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    @Override // as5
    public final void U() {
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
    }
}
