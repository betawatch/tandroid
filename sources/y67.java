// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class y67 extends FrameLayout {
    public final sd0 a;
    public final cg0 b;
    public final hua c;
    public final hua d;
    public ewb e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public y67(Context context, final x67 x67Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new sd0((wie) null);
        cg0 cg0Var = new cg0(getContext());
        this.b = cg0Var;
        hua huaVar = new hua(getContext());
        this.c = huaVar;
        hua huaVar2 = new hua(getContext());
        this.d = huaVar2;
        cg0Var.setRoundRadius(nm.M(23.0f));
        addView(cg0Var, nqh.d(46, 46.0f, ki6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        final byte b = 1;
        huaVar.setMaxLines(1);
        cke.W(huaVar, aje.A6, null);
        huaVar.setTextSize(17);
        huaVar.setTypeface(nm.o());
        boolean z2 = ki6.a0;
        addView(huaVar, nqh.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        huaVar2.setGravity(ki6.a0 ? 5 : 3);
        huaVar2.setMaxLines(1);
        cke.W(huaVar2, aje.s6, null);
        huaVar2.setTextSize(14);
        boolean z3 = ki6.a0;
        addView(huaVar2, nqh.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = nm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(sie.f(aje.xi, 16.0f));
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(ki6.M0(z ? 2131754371 : 2131754366, null));
        cke.X(textView, aje.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(nm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: w67
            public final /* synthetic */ y67 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                x67 x67Var2 = x67Var;
                y67 y67Var = this.b;
                switch (b2) {
                    case 0:
                        ewb ewbVar = y67Var.e;
                        if (ewbVar != null) {
                            ((k77) x67Var2).d(ewbVar, true);
                            break;
                        }
                        break;
                    default:
                        ewb ewbVar2 = y67Var.e;
                        if (ewbVar2 != null) {
                            ((k77) x67Var2).d(ewbVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = ki6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, nqh.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = vs8.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = nm.M(16.0f);
        textView2.setBackground(aje.h0(M2, M2, M2, M2, 0, aje.v0(null, aje.c6, false), -16777216));
        textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(ki6.M0(2131751292, null));
        cke.X(textView2, aje.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(nm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: w67
            public final /* synthetic */ y67 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                x67 x67Var2 = x67Var;
                y67 y67Var = this.b;
                switch (b2) {
                    case 0:
                        ewb ewbVar = y67Var.e;
                        if (ewbVar != null) {
                            ((k77) x67Var2).d(ewbVar, true);
                            break;
                        }
                        break;
                    default:
                        ewb ewbVar2 = y67Var.e;
                        if (ewbVar2 != null) {
                            ((k77) x67Var2).d(ewbVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, nm.M(32.0f), ki6.a0 ? 5 : 3);
        layoutParams.topMargin = nm.M(62.0f);
        layoutParams.leftMargin = ki6.a0 ? 0 : (int) (nm.M(79.0f) + e);
        layoutParams.rightMargin = ki6.a0 ? (int) (e + nm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public cg0 getAvatarImageView() {
        return this.b;
    }

    public ewb getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(72.0f) : 0), getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(107.0f), TLObject.FLAG_30));
    }
}
