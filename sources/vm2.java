// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vm2 extends FrameLayout {
    public final uw a;
    public rm2 b;
    public fkc c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public vm2(Activity activity, tn4 tn4Var) {
        super(activity);
        uw uwVar = new uw(this, activity);
        this.a = uwVar;
        uwVar.setAdapter(new tm2(this, activity, tn4Var, (byte) 0));
        uwVar.setLayoutManager(new g96(0, false));
        uwVar.setClipToPadding(false);
        uwVar.setVisibility(8);
        uwVar.setWillNotDraw(false);
        uwVar.setOnItemClickListener(new u(this, (byte) 14));
        addView(uwVar, j0f.c(56.0f, -1));
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.e == z) {
            return;
        }
        this.e = z;
        uw uwVar = this.a;
        if (!z2) {
            this.d = z ? 1.0f : 0.0f;
            uwVar.invalidate();
            uwVar.setVisibility(z ? 0 : 8);
            return;
        }
        uwVar.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d, z ? 1.0f : 0.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new gt1(this, (byte) 16));
        this.f.addListener(new z7((byte) 21, (Object) this, z));
        this.f.setInterpolator(j63.h);
        this.f.setDuration(340L);
        this.f.start();
    }

    public void setOnLayoutClick(fkc fkcVar) {
        this.c = fkcVar;
    }

    public void setSelected(rm2 rm2Var) {
        this.b = rm2Var;
        pl.X3(this.a);
    }
}
