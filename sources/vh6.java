// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vh6 extends FrameLayout implements evb {
    public final hvb a;
    public final FrameLayout b;
    public int c;
    public boolean d;

    public vh6(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setBackground(dvb.e(lvb.v0(lvb.Fi, hvbVar), 8.0f));
        addView(frameLayout, j0f.d(-1, 48.0f, 51, 16.0f, 10.0f, 16.0f, 0.0f));
        gta gtaVar = new gta(context);
        gtaVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        gtaVar.setGravity(17);
        gtaVar.setDrawablePadding(pl.M(8.0f));
        jwb.W(gtaVar, lvb.Ji, hvbVar);
        gtaVar.setTextSize(14);
        gtaVar.l(ag6.M0(2131751393, null), false);
        gtaVar.setLeftDrawable(R.drawable.filled_directions);
        gtaVar.setTypeface(pl.o());
        frameLayout.addView(gtaVar, j0f.c(-1.0f, -1));
        frameLayout.setOutlineProvider(ppc.b);
        frameLayout.setClipToOutline(true);
        x6f.b(frameLayout, 0.02f, 1.2f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(73.0f), TLObject.FLAG_30));
    }

    public void setOnButtonClick(View.OnClickListener onClickListener) {
        this.b.setOnClickListener(onClickListener);
    }

    @Override // evb
    public final void updateColors() {
        try {
            int v0 = lvb.v0(lvb.Fi, this.a);
            FrameLayout frameLayout = this.b;
            if (frameLayout != null && (v0 != this.c || this.d != lvb.I.o())) {
                this.d = lvb.I.o();
                this.c = v0;
                lvb.F1(frameLayout.getBackground(), v0, false);
                lvb.F1(frameLayout.getBackground(), dvb.b(v0), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
