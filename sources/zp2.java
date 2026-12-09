// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zp2 extends FrameLayout implements fwb {
    public final iwb a;
    public final lf0 b;
    public final TextView c;
    public final TextView d;
    public final ImageView e;

    public zp2(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(bm.M(7.3125f));
        addView(lf0Var, k1f.d(26, 26.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, k1f.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        addView(linearLayout, k1f.d(-1, -2.0f, 19, 58.0f, 0.0f, 48.0f, 1.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        updateColors();
    }

    public final void a(int i, TLRPC.Chat chat) {
        if (chat == null) {
            return;
        }
        TLRPC.ChatFull N0 = xi7.s1(i).N0(chat.id);
        setTitle(gi3.t(chat));
        setSubtitle(kh6.G(N0 != null ? N0.linked_peers.size() : 0, "CommunityWithChats", new Object[0]));
        this.b.g(chat, new zc0(chat));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable = nwb.R0;
        lf0 lf0Var = this.b;
        mt3.a(canvas, drawable, (lf0Var.getWidth() / 2.0f) + lf0Var.getLeft(), (lf0Var.getHeight() / 2.0f) + lf0Var.getTop(), lf0Var.getHeight());
        super.dispatchDraw(canvas);
        iwb iwbVar = this.a;
        Paint e = iwbVar != null ? iwbVar.e("paintDivider") : null;
        if (e == null) {
            e = nwb.j0;
        }
        canvas.drawLine(bm.M(58.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, e);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // fwb
    public final void updateColors() {
        int i = nwb.z6;
        iwb iwbVar = this.a;
        this.e.setColorFilter(nwb.w0(i, iwbVar));
        this.c.setTextColor(nwb.w0(nwb.G6, iwbVar));
        this.d.setTextColor(nwb.w0(i, iwbVar));
    }
}
