// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vd7 extends FrameLayout {
    public final je0 a;
    public final vg0 b;
    public final i5b c;
    public final i5b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public vd7(Context context, final ud7 ud7Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new je0((krd) null);
        vg0 vg0Var = new vg0(getContext());
        this.b = vg0Var;
        i5b i5bVar = new i5b(getContext());
        this.c = i5bVar;
        i5b i5bVar2 = new i5b(getContext());
        this.d = i5bVar2;
        vg0Var.setRoundRadius(an.M(23.0f));
        addView(vg0Var, tzg.d(46, 46.0f, qo6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        final byte b = 1;
        i5bVar.setMaxLines(1);
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTextSize(17);
        i5bVar.setTypeface(an.o());
        boolean z2 = qo6.a0;
        addView(i5bVar, tzg.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        i5bVar2.setGravity(qo6.a0 ? 5 : 3);
        i5bVar2.setMaxLines(1);
        qsd.W(i5bVar2, ord.s6, null);
        i5bVar2.setTextSize(14);
        boolean z3 = qo6.a0;
        addView(i5bVar2, tzg.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = an.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(grd.f(ord.xi, 16.0f));
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(qo6.M0(z ? 2131754371 : 2131754366, null));
        qsd.X(textView, ord.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: td7
            public final /* synthetic */ vd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                ud7 ud7Var2 = ud7Var;
                vd7 vd7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = vd7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = vd7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = qo6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, tzg.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float e = g19.e(textView, textView.getPaint()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = an.M(16.0f);
        textView2.setBackground(ord.h0(M2, M2, M2, M2, 0, ord.v0(null, ord.c6, false), -16777216));
        textView2.setGravity((qo6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(qo6.M0(2131751292, null));
        qsd.X(textView2, ord.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(an.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: td7
            public final /* synthetic */ vd7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ud7 ud7Var2 = ud7Var;
                vd7 vd7Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = vd7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = vd7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, an.M(32.0f), qo6.a0 ? 5 : 3);
        layoutParams.topMargin = an.M(62.0f);
        layoutParams.leftMargin = qo6.a0 ? 0 : (int) (an.M(79.0f) + e);
        layoutParams.rightMargin = qo6.a0 ? (int) (e + an.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public vg0 getAvatarImageView() {
        return this.b;
    }

    public TLRPC.TL_chatInviteImporter getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f) {
            canvas.drawLine(qo6.a0 ? 0.0f : an.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(72.0f) : 0), getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(107.0f), TLObject.FLAG_30));
    }
}
