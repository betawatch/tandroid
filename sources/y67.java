// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y67 extends FrameLayout {
    public final ad0 a;
    public final mf0 b;
    public final wva c;
    public final wva d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public y67(Context context, final x67 x67Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new ad0((ayb) null);
        mf0 mf0Var = new mf0(getContext());
        this.b = mf0Var;
        wva wvaVar = new wva(getContext());
        this.c = wvaVar;
        wva wvaVar2 = new wva(getContext());
        this.d = wvaVar2;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, j3f.d(46, 46.0f, ii6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        final byte b = 1;
        wvaVar.setMaxLines(1);
        gzb.W(wvaVar, eyb.A6, null);
        wvaVar.setTextSize(17);
        wvaVar.setTypeface(bm.o());
        boolean z2 = ii6.a0;
        addView(wvaVar, j3f.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        wvaVar2.setGravity(ii6.a0 ? 5 : 3);
        wvaVar2.setMaxLines(1);
        gzb.W(wvaVar2, eyb.s6, null);
        wvaVar2.setTextSize(14);
        boolean z3 = ii6.a0;
        addView(wvaVar2, j3f.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = bm.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(wxb.f(eyb.xi, 16.0f));
        textView.setGravity((ii6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(ii6.M0(z ? 2131754371 : 2131754366, null));
        gzb.X(textView, eyb.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(bm.o());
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
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = y67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((k77) x67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = y67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((k77) x67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = ii6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, j3f.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = bm.M(16.0f);
        textView2.setBackground(eyb.g0(M2, M2, M2, M2, 0, eyb.v0(null, eyb.c6, false), -16777216));
        textView2.setGravity((ii6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(ii6.M0(2131751328, null));
        gzb.X(textView2, eyb.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(bm.o());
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
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = y67Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((k77) x67Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = y67Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((k77) x67Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, bm.M(32.0f), ii6.a0 ? 5 : 3);
        layoutParams.topMargin = bm.M(62.0f);
        layoutParams.leftMargin = ii6.a0 ? 0 : (int) (bm.M(79.0f) + measureText);
        layoutParams.rightMargin = ii6.a0 ? (int) (measureText + bm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public mf0 getAvatarImageView() {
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
            canvas.drawLine(ii6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight() - 1, eyb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(107.0f), TLObject.FLAG_30));
    }
}
