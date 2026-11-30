// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w17 extends FrameLayout {
    public final rb0 a;
    public final de0 b;
    public final qoa c;
    public final qoa d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public w17(Context context, final v17 v17Var, boolean z) {
        super(context);
        int i;
        float f;
        this.a = new rb0((kqb) null);
        de0 de0Var = new de0(getContext());
        this.b = de0Var;
        qoa qoaVar = new qoa(getContext());
        this.c = qoaVar;
        qoa qoaVar2 = new qoa(getContext());
        this.d = qoaVar2;
        de0Var.setRoundRadius(gl.M(23.0f));
        addView(de0Var, que.d(46, 46.0f, sc6.a0 ? 5 : 3, 12.0f, 8.0f, 12.0f, 0.0f));
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        final byte b = 1;
        qoaVar.setMaxLines(1);
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(17);
        qoaVar.setTypeface(gl.o());
        boolean z2 = sc6.a0;
        addView(qoaVar, que.d(-1, -2.0f, 48, z2 ? 12.0f : 74.0f, 12.0f, z2 ? 74.0f : 12.0f, 0.0f));
        qoaVar2.setGravity(sc6.a0 ? 5 : 3);
        qoaVar2.setMaxLines(1);
        nrb.W(qoaVar2, pqb.y6, null);
        qoaVar2.setTextSize(14);
        boolean z3 = sc6.a0;
        addView(qoaVar2, que.d(-1, -2.0f, 48, z3 ? 12.0f : 74.0f, 36.0f, z3 ? 74.0f : 12.0f, 0.0f));
        int M = gl.M(17.0f);
        TextView textView = new TextView(getContext());
        Object[] objArr = 0;
        textView.setBackground(gqb.f(pqb.Fi, 16.0f));
        textView.setGravity((sc6.a0 ? 5 : 3) | 16);
        textView.setMaxLines(1);
        textView.setPadding(M, 0, M, 0);
        textView.setText(sc6.M0(z ? 2131754371 : 2131754366, null));
        nrb.X(textView, pqb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(gl.o());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: u17
            public final /* synthetic */ w17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = objArr2;
                v17 v17Var2 = v17Var;
                w17 w17Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = w17Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = w17Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        boolean z4 = sc6.a0;
        if (z4) {
            i = 5;
            f = 0.0f;
        } else {
            i = 3;
            f = 73.0f;
        }
        addView(textView, que.d(-2, 32.0f, i, f, 62.0f, z4 ? 73.0f : 0.0f, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M << 1);
        TextView textView2 = new TextView(getContext());
        int M2 = gl.M(16.0f);
        textView2.setBackground(pqb.i0(M2, M2, M2, M2, 0, pqb.w0(null, pqb.i6, false), -16777216));
        textView2.setGravity((sc6.a0 ? 5 : 3) | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M, 0, M, 0);
        textView2.setText(sc6.M0(2131751326, null));
        nrb.X(textView2, pqb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(gl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: u17
            public final /* synthetic */ w17 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                v17 v17Var2 = v17Var;
                w17 w17Var = this.b;
                switch (b2) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = w17Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter, true);
                            break;
                        }
                        break;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = w17Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((i27) v17Var2).d(tL_chatInviteImporter2, false);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, gl.M(32.0f), sc6.a0 ? 5 : 3);
        layoutParams.topMargin = gl.M(62.0f);
        layoutParams.leftMargin = sc6.a0 ? 0 : (int) (gl.M(79.0f) + measureText);
        layoutParams.rightMargin = sc6.a0 ? (int) (measureText + gl.M(79.0f)) : 0;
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
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(72.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(107.0f), TLObject.FLAG_30));
    }
}
