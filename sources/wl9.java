// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wl9 extends LinearLayout {
    public final ArrayList a;
    public final ul9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final nj6 e;

    public wl9(Context context) {
        super(context);
        this.a = new ArrayList();
        setOrientation(1);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, hyg.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        l69 l69Var = new l69(context, (byte) 3);
        ImageView imageView = new ImageView(l69Var.getContext());
        imageView.setImageResource(R.drawable.msg_arrow_avatar);
        hrd.s(imageView, fqd.y6, null, PorterDuff.Mode.SRC_ATOP);
        l69Var.addView(imageView);
        frameLayout.addView(l69Var, hyg.e(24, 24, 17));
        ul9 ul9Var = new ul9(context);
        this.b = ul9Var;
        ul9Var.setLayerType(2, null);
        frameLayout.addView(ul9Var, hyg.e(70, 70, 17));
        addView(frameLayout, hyg.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131753276, null));
        textView.setTextSize(1, 20.0f);
        hrd.X(textView, fqd.A6, null);
        addView(textView, hyg.t(-2, -2, 1, 0, 15, 0, 7));
        nj6 nj6Var = new nj6(getContext(), null);
        this.e = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setGravity(1);
        hrd.X(nj6Var, fqd.d5, null);
        nj6Var.setLineSpacing(nj6Var.getLineSpacingExtra(), nj6Var.getLineSpacingMultiplier() * 1.1f);
        addView(nj6Var, hyg.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        ul9 ul9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(wp7.w1(aee.w0).O0(Long.valueOf(-cm3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        c93 c93Var = c93.f;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (true) {
            arrayList2 = this.a;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i3);
            i3++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
            if (!arrayList2.contains(chat2)) {
                arrayList5.add(chat2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
            if (!arrayList3.contains(chat3)) {
                arrayList4.add(chat3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        while (true) {
            frameLayout = this.d;
            if (i5 >= frameLayout.getChildCount()) {
                break;
            }
            ul9 ul9Var2 = (ul9) frameLayout.getChildAt(i5);
            if (ul9Var2.getTag() == null) {
                arrayList6.add(ul9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            ul9 ul9Var3 = new ul9(getContext());
            ul9Var3.setLayerType(2, null);
            ul9Var3.d = chat4;
            je0 je0Var = ul9Var3.e;
            je0Var.p(chat4);
            ul9Var3.a.g(chat4, je0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(ul9Var3, i, hyg.e(70, 70, 17));
            ul9Var3.setTranslationX(an.M(23.0f) * (-size5));
            ul9Var3.setAlpha(0.0f);
            ul9Var3.setScaleX(0.1f);
            ul9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            ul9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(c93Var).setDuration(200L).start();
            if (size5 == 0) {
                hx hxVar = ul9Var3.b;
                hxVar.setScaleY(1.0f);
                hxVar.setScaleX(1.0f);
                hxVar.setAlpha(1.0f);
            }
            arrayList5 = arrayList7;
            i = 0;
        }
        ArrayList arrayList8 = arrayList5;
        int size6 = arrayList4.size();
        int i7 = 0;
        while (true) {
            int i8 = 1;
            if (i7 >= size6) {
                break;
            }
            Object obj5 = arrayList4.get(i7);
            i7++;
            TLRPC.Chat chat5 = (TLRPC.Chat) obj5;
            int size7 = arrayList6.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size7) {
                    ul9Var = null;
                    break;
                }
                Object obj6 = arrayList6.get(i9);
                i9++;
                ul9Var = (ul9) obj6;
                if (ul9Var.d == chat5) {
                    break;
                }
            }
            if (ul9Var != null) {
                ul9Var.setTag("REMOVED");
                ul9Var.animate().alpha(0.0f).translationXBy(an.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(c93Var).setDuration(200L).setListener(new vl9(this, ul9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    ul9 ul9Var4 = (ul9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (ul9Var4 != ul9Var) {
                        i10++;
                        ViewPropertyAnimator interpolator = ul9Var4.animate().translationX((-(size9 - i10)) * an.M(23.0f)).setInterpolator(c93Var);
                        frameLayout3 = frameLayout;
                        interpolator.setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (w50.g(i8, arrayList6) == ul9Var && arrayList6.size() > i8) {
                    ((ul9) w50.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((ul9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((ul9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(c93Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        ul9 ul9Var5 = this.b;
        if (ul9Var5.d == null) {
            ul9Var5.d = chat;
            je0 je0Var2 = ul9Var5.e;
            je0Var2.p(chat);
            ul9Var5.a.g(chat, je0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (arrayList2.isEmpty() || arrayList2.size() == 1) {
            frameLayout5.animate().setInterpolator(c93Var).translationX(0.0f).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(c93Var).translationX(an.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        }
        ul9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(c93Var).translationX(0.0f).setDuration(200L).start();
            ul9Var5.animate().setInterpolator(c93Var).translationX(0.0f).setDuration(200L).start();
        } else {
            frameLayout4.animate().setInterpolator(c93Var).translationX(-an.M(48.0f)).setDuration(200L).start();
            ul9Var5.animate().setInterpolator(c93Var).translationX(an.M(48.0f)).setDuration(200L).start();
        }
    }
}
