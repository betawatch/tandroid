// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y27 extends FrameLayout {
    public final rb0 a;
    public final de0 b;
    public final xpa c;
    public final xpa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public y27(Context context, final x27 x27Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new rb0((trb) null);
        de0 de0Var = new de0(getContext());
        this.b = de0Var;
        xpa xpaVar = new xpa(getContext());
        this.c = xpaVar;
        xpa xpaVar2 = new xpa(getContext());
        this.d = xpaVar2;
        de0Var.setRoundRadius(hl.M(23.0f));
        addView(de0Var, rwe.d(46, 46.0f, xd6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        final byte b = 1;
        xpaVar.setMaxLines(1);
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(17);
        xpaVar.setTypeface(hl.o());
        boolean z2 = xd6.a0;
        addView(xpaVar, rwe.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        xpaVar2.setGravity(xd6.a0 ? 5 : 3);
        xpaVar2.setMaxLines(1);
        vsb.W(xpaVar2, xrb.y6, null);
        xpaVar2.setTextSize(14);
        boolean z3 = xd6.a0;
        addView(xpaVar2, rwe.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = hl.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(prb.f(xrb.Fi, 16.0f));
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(xd6.M0(z ? 2131754371 : 2131754366, null));
        vsb.X(textView, xrb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(hl.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: w27
            public final /* synthetic */ y27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                x27 x27Var2 = x27Var;
                y27 y27Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = y27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = y27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = xd6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, rwe.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = hl.M(16.0f);
        textView2.setBackground(xrb.i0(M2, M2, M2, M2, 0, xrb.w0(null, xrb.i6, false), -16777216));
        textView2.setGravity((xd6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(xd6.M0(2131751326, null));
        vsb.X(textView2, xrb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(hl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: w27
            public final /* synthetic */ y27 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                x27 x27Var2 = x27Var;
                y27 y27Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = y27Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = y27Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((k37) x27Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, hl.M(32.0f), xd6.a0 ? 5 : 3);
        layoutParams.topMargin = hl.M(62.0f);
        layoutParams.leftMargin = xd6.a0 ? 0 : (int) (hl.M(79.0f) + measureText);
        layoutParams.rightMargin = xd6.a0 ? (int) (measureText + hl.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public de0 getAvatarImageView() {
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
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(72.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(107.0f), TLObject.FLAG_30));
    }
}
