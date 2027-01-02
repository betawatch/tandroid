// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class z17 extends FrameLayout {
    public final md0 a;
    public final vf0 b;
    public final nka c;
    public final nka d;
    public inb e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public z17(Context context, final a27 a27Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new md0((ave) null);
        vf0 vf0Var = new vf0(getContext());
        this.b = vf0Var;
        nka nkaVar = new nka(getContext());
        this.c = nkaVar;
        nka nkaVar2 = new nka(getContext());
        this.d = nkaVar2;
        vf0Var.setRoundRadius(pm.M(23.0f));
        addView(vf0Var, f2i.d(46, 46.0f, md6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        final byte b = 1;
        nkaVar.setMaxLines(1);
        fwe.W(nkaVar, eve.A6, null);
        nkaVar.setTextSize(17);
        nkaVar.setTypeface(pm.o());
        boolean z2 = md6.a0;
        addView(nkaVar, f2i.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        nkaVar2.setGravity(md6.a0 ? 5 : 3);
        nkaVar2.setMaxLines(1);
        fwe.W(nkaVar2, eve.s6, null);
        nkaVar2.setTextSize(14);
        boolean z3 = md6.a0;
        addView(nkaVar2, f2i.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = pm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(wue.f(eve.xi, 16.0f));
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(md6.M0(z ? 2131754371 : 2131754366, null));
        fwe.X(textView, eve.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(pm.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: y17
            public final /* synthetic */ z17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                a27 a27Var2 = a27Var;
                z17 z17Var = this.b;
                switch (b2) {
                    case 0:
                        inb inbVar = z17Var.e;
                        if (inbVar != null) {
                            a27Var2.d(inbVar, true);
                            break;
                        }
                        break;
                    default:
                        inb inbVar2 = z17Var.e;
                        if (inbVar2 != null) {
                            a27Var2.d(inbVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = md6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, f2i.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = qm8.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = pm.M(16.0f);
        textView2.setBackground(eve.h0(M2, M2, M2, M2, 0, eve.v0(null, eve.c6, false), -16777216));
        textView2.setGravity((md6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(md6.M0(2131751292, null));
        fwe.X(textView2, eve.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(pm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: y17
            public final /* synthetic */ z17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                a27 a27Var2 = a27Var;
                z17 z17Var = this.b;
                switch (b2) {
                    case 0:
                        inb inbVar = z17Var.e;
                        if (inbVar != null) {
                            a27Var2.d(inbVar, true);
                            break;
                        }
                        break;
                    default:
                        inb inbVar2 = z17Var.e;
                        if (inbVar2 != null) {
                            a27Var2.d(inbVar2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, pm.M(32.0f), md6.a0 ? 5 : 3);
        layoutParams.topMargin = pm.M(62.0f);
        layoutParams.leftMargin = md6.a0 ? 0 : (int) (pm.M(79.0f) + e);
        layoutParams.rightMargin = md6.a0 ? (int) (e + pm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public vf0 getAvatarImageView() {
        return this.b;
    }

    public inb getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(72.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(107.0f), TLObject.FLAG_30));
    }
}
