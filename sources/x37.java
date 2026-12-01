// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x37 extends FrameLayout {
    public final bc0 a;
    public final ne0 b;
    public final dra c;
    public final dra d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public x37(Context context, final w37 w37Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new bc0((ysb) null);
        ne0 ne0Var = new ne0(getContext());
        this.b = ne0Var;
        dra draVar = new dra(getContext());
        this.c = draVar;
        dra draVar2 = new dra(getContext());
        this.d = draVar2;
        ne0Var.setRoundRadius(gl.M(23.0f));
        addView(ne0Var, uxe.d(46, 46.0f, ve6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        draVar.setGravity(ve6.a0 ? 5 : 3);
        final byte b = 1;
        draVar.setMaxLines(1);
        aub.W(draVar, ctb.G6, null);
        draVar.setTextSize(17);
        draVar.setTypeface(gl.o());
        boolean z2 = ve6.a0;
        addView(draVar, uxe.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        draVar2.setGravity(ve6.a0 ? 5 : 3);
        draVar2.setMaxLines(1);
        aub.W(draVar2, ctb.y6, null);
        draVar2.setTextSize(14);
        boolean z3 = ve6.a0;
        addView(draVar2, uxe.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = gl.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(usb.f(ctb.Fi, 16.0f));
        textView.setGravity((ve6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(ve6.M0(z ? 2131754371 : 2131754366, null));
        aub.X(textView, ctb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: v37
            public final /* synthetic */ x37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                w37 w37Var2 = w37Var;
                x37 x37Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = x37Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((j47) w37Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = x37Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((j47) w37Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = ve6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, uxe.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = gl.M(16.0f);
        textView2.setBackground(ctb.i0(M2, M2, M2, M2, 0, ctb.w0(null, ctb.i6, false), -16777216));
        textView2.setGravity((ve6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(ve6.M0(2131751326, null));
        aub.X(textView2, ctb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(gl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: v37
            public final /* synthetic */ x37 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                w37 w37Var2 = w37Var;
                x37 x37Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = x37Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((j47) w37Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = x37Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((j47) w37Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, gl.M(32.0f), ve6.a0 ? 5 : 3);
        layoutParams.topMargin = gl.M(62.0f);
        layoutParams.leftMargin = ve6.a0 ? 0 : (int) (gl.M(79.0f) + measureText);
        layoutParams.rightMargin = ve6.a0 ? (int) (measureText + gl.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public ne0 getAvatarImageView() {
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
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(72.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(107.0f), TLObject.FLAG_30));
    }
}
