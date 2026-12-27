// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class xy7 extends e11 implements ypd {
    public kce R1;
    public final ViewGroup S1;
    public final Paint T1;
    public float U1;

    public xy7(Context context, ViewGroup viewGroup, bqd bqdVar) {
        super(context, (e) null, true, false, bqdVar);
        this.T1 = new Paint();
        this.t1 = 0.1f;
        this.S1 = viewGroup;
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, 0);
        updateColors();
        this.R1.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new i35((Object) this, (byte) 22), this.K0);
        this.R1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return null;
    }

    @Override // e11
    public void K0(float f) {
        this.U1 = f;
        if (this.H != null) {
            this.H.setTranslationY(Math.max((this.b.getY() + f) + this.u0, this.H.getHeight() + (an.M(56.0f) + an.m)) - this.H.getBottom());
        }
    }

    @Override // d01
    public final void T(Canvas canvas) {
        float width;
        float f;
        uz0 uz0Var = this.c;
        float height = uz0Var.getHeight();
        float max = Math.max(height - an.n, this.b.getY() + this.U1 + this.u0);
        if (max >= height) {
            return;
        }
        if (this.b.getWidth() < uz0Var.getWidth()) {
            f = this.b.getX() + this.v0;
            width = (this.b.getX() + this.b.getWidth()) - this.v0;
        } else {
            width = uz0Var.getWidth();
            f = 0.0f;
        }
        canvas.drawRect(f, max, width, height, this.T1);
    }

    public int U0() {
        return fqd.u0(fqd.U6, this.K0);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.U6));
    }

    @Override // d01, android.app.Dialog
    public void show() {
        if (getWindow() != null) {
            an.T(getWindow());
        }
        super.show();
        int U0 = U0();
        u0(U0);
        an.n3(this, an.B(U0) > 0.721f);
        if (getWindow() != null) {
            getWindow().getDecorView().requestApplyInsets();
        }
    }

    @Override // d01
    public final void u0(int i) {
        super.u0(i);
        an.t3(this, 0, false, null);
    }

    @Override // ypd
    public final void updateColors() {
        int U0 = U0();
        this.T1.setColor(U0);
        p0(U0);
        E(U0);
        ViewGroup viewGroup = this.S1;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }
}
