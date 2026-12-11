// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z57 extends FrameLayout {
    public final zc0 a;
    public final lf0 b;
    public final kua c;
    public final kua d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public z57(Context context, final y57 y57Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new zc0((ewb) null);
        lf0 lf0Var = new lf0(getContext());
        this.b = lf0Var;
        kua kuaVar = new kua(getContext());
        this.c = kuaVar;
        kua kuaVar2 = new kua(getContext());
        this.d = kuaVar2;
        lf0Var.setRoundRadius(am.M(23.0f));
        addView(lf0Var, b1f.d(46, 46.0f, jh6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        final byte b = 1;
        kuaVar.setMaxLines(1);
        hxb.W(kuaVar, jwb.G6, null);
        kuaVar.setTextSize(17);
        kuaVar.setTypeface(am.o());
        boolean z2 = jh6.a0;
        addView(kuaVar, b1f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        kuaVar2.setGravity(jh6.a0 ? 5 : 3);
        kuaVar2.setMaxLines(1);
        hxb.W(kuaVar2, jwb.y6, null);
        kuaVar2.setTextSize(14);
        boolean z3 = jh6.a0;
        addView(kuaVar2, b1f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = am.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(awb.f(jwb.Di, 16.0f));
        textView.setGravity((jh6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(jh6.M0(z ? 2131754371 : 2131754366, null));
        hxb.X(textView, jwb.Hi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(am.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: x57
            public final /* synthetic */ z57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                y57 y57Var2 = y57Var;
                z57 z57Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = z57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((l67) y57Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = z57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((l67) y57Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = jh6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, b1f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = am.M(16.0f);
        textView2.setBackground(jwb.i0(M2, M2, M2, M2, 0, jwb.x0(null, jwb.i6, false), -16777216));
        textView2.setGravity((jh6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(jh6.M0(2131751328, null));
        hxb.X(textView2, jwb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(am.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: x57
            public final /* synthetic */ z57 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                y57 y57Var2 = y57Var;
                z57 z57Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = z57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((l67) y57Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = z57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((l67) y57Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, am.M(32.0f), jh6.a0 ? 5 : 3);
        layoutParams.topMargin = am.M(62.0f);
        layoutParams.leftMargin = jh6.a0 ? 0 : (int) (am.M(79.0f) + measureText);
        layoutParams.rightMargin = jh6.a0 ? (int) (measureText + am.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public lf0 getAvatarImageView() {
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
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(72.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(107.0f), TLObject.FLAG_30));
    }
}
