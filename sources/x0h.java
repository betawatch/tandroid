// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class x0h {
    public static void a(w66 w66Var, LinearLayout linearLayout, bqd bqdVar, String str, String str2, boolean z, HashSet hashSet, String str3, e18 e18Var) {
        int i = fqd.y8;
        c8 c8Var = new c8(0, bqdVar, linearLayout.getContext(), false, false);
        c8Var.setPadding(an.M(16.0f), 0, an.M(15.0f), 0);
        c8Var.setText(str2);
        c8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = fqd.A6;
        c8Var.d(fqd.u0(i2, bqdVar), fqd.u0(i2, bqdVar));
        c8Var.setSelectorColor(fqd.q1(0.12f, fqd.u0(i, bqdVar)));
        sna snaVar = new sna(str, str3, z, hashSet, c8Var, bqdVar);
        snaVar.run();
        if (z) {
            c8Var.setOnClickListener(new wh((Object) str, (Object) str3, (Object) hashSet, (Object) snaVar, (byte) 13));
        } else {
            c8Var.setOnClickListener(new ac3(w66Var, TextUtils.equals(str, str3), e18Var, str));
        }
        linearLayout.addView(c8Var, hyg.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, e18 e18Var, ege egeVar) {
        int i;
        float f;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        bqd resourceProvider = eVar.getResourceProvider();
        byte b = 1;
        boolean z = hashSet != null;
        w66 K = w66.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = an.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = g09.C(6.0f, view.getHeight() + iArr[1], rect.bottom - an.M(8.0f));
        } else {
            i = 0;
        }
        boolean z2 = z && i >= an.M(192.0f) + (an.M(48.0f) + 1);
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - an.M(12.0f), Math.max(an.M(220.0f) + an.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - r9, an.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - r9, an.M(8.0f) + (-an.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = an.M(1.0f);
            K.d0(-an.M(16.0f), an.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-an.M(2.0f), M, -an.M(3.0f), M);
            K.Z(fqd.Z(an.M(10.0f), fqd.u0(fqd.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = dd9.j(context, 1);
        int u0 = fqd.u0(fqd.y8, resourceProvider);
        fqd.u0(fqd.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        int q1 = fqd.q1(0.6f, fqd.u0(fqd.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(q1, mode);
        frameLayout.addView(imageView, hyg.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(oo6.M0(2131745398, null));
        editTextBoldCursor.setHintColor(fqd.u0(fqd.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(fqd.u0(fqd.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(an.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, b));
        frameLayout.addView(editTextBoldCursor, hyg.d(-1, -1.0f, q28.D1, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setColorFilter(q1, mode);
        imageView2.setBackground(fqd.d0(fqd.q1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(oo6.M0(2131752022, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, hyg.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, hyg.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(fqd.u0(fqd.X6, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        yo3 yo3Var = new yo3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        yo3Var.addView(linearLayout);
        j.addView(yo3Var, hyg.l(1.0f, -1, 0));
        c37 c37Var = new c37(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, e18Var, (byte) 5);
        c37Var.run();
        editTextBoldCursor.addTextChangedListener(new br2(imageView2, c37Var, yo3Var));
        K.p = new zo7(editTextBoldCursor, z, egeVar, hashSet);
        int M2 = an.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(an.M(144.0f), Math.min(M2, (rect2.bottom - an.M(f)) - (an.M(6.0f) + (an.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(an.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new s08(j, new int[]{TLObject.FLAG_31, 0}, M2, Math.min(M2, an.M(216.0f) + an.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
