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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class wwh {
    public static void a(h16 h16Var, LinearLayout linearLayout, ule uleVar, String str, String str2, boolean z, HashSet hashSet, String str3, uv7 uv7Var) {
        int i = yle.y8;
        a8 a8Var = new a8(0, uleVar, linearLayout.getContext(), false, false);
        a8Var.setPadding(nm.M(16.0f), 0, nm.M(15.0f), 0);
        a8Var.setText(str2);
        a8Var.getTextView().setTextSize(1, 16.0f);
        int i2 = yle.A6;
        a8Var.d(yle.u0(i2, uleVar), yle.u0(i2, uleVar));
        a8Var.setSelectorColor(yle.q1(0.12f, yle.u0(i, uleVar)));
        jga jgaVar = new jga(str, str3, z, hashSet, a8Var, uleVar);
        jgaVar.run();
        if (z) {
            a8Var.setOnClickListener(new th((Object) str, (Object) str3, (Object) hashSet, (Object) jgaVar, (byte) 13));
        } else {
            a8Var.setOnClickListener(new f93(h16Var, TextUtils.equals(str, str3), uv7Var, str));
        }
        linearLayout.addView(a8Var, euh.o(-1, -2));
    }

    public static void b(e eVar, View view, String str, HashSet hashSet, uv7 uv7Var, ubf ubfVar) {
        int i;
        float f;
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        ule resourceProvider = eVar.getResourceProvider();
        byte b = 1;
        boolean z = hashSet != null;
        h16 K = h16.K(eVar, view);
        K.u = false;
        K.v = true;
        K.C = nm.M(16.0f);
        if (z) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            i = nu8.C(6.0f, view.getHeight() + iArr[1], rect.bottom - nm.M(8.0f));
        } else {
            i = 0;
        }
        boolean z2 = z && i >= nm.M(192.0f) + (nm.M(48.0f) + 1);
        if (z) {
            K.Y(5);
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int min = Math.min(view.getRootView().getWidth() - nm.M(12.0f), Math.max(nm.M(220.0f) + nm.M(12.0f), view.getWidth() + iArr2[0]));
            if (z2) {
                K.n0 = true;
                K.d0(min - r9, nm.M(6.0f) + view.getHeight());
            } else {
                K.l0 = true;
                K.d0(min - r9, nm.M(8.0f) + (-nm.M(6.0f)));
            }
            f = 8.0f;
        } else {
            K.n0 = true;
            K.i = (byte) 3;
            int M = nm.M(1.0f);
            K.d0(-nm.M(16.0f), nm.M(6.0f) + view.getHeight() + M);
            f = 8.0f;
            K.G.set(-nm.M(2.0f), M, -nm.M(3.0f), M);
            K.Z(yle.Z(nm.M(10.0f), yle.u0(yle.X5, resourceProvider)));
        }
        K.t = !z;
        K.q0 = true;
        K.s = (short) 51;
        LinearLayout j = y69.j(context, 1);
        int u0 = yle.u0(yle.y8, resourceProvider);
        yle.u0(yle.z8, resourceProvider);
        K.i0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(R.drawable.outline_search_1_24);
        int q1 = yle.q1(0.6f, yle.u0(yle.A6, resourceProvider));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(q1, mode);
        frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 16.0f, 0.0f, 0.0f, 0.0f));
        int i2 = i;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setTextColor(u0);
        editTextBoldCursor.setHintText(fj6.M0(2131745365, null));
        editTextBoldCursor.setHintColor(yle.u0(yle.s6, resourceProvider));
        editTextBoldCursor.setCursorColor(yle.u0(yle.xi, resourceProvider));
        editTextBoldCursor.setCursorSize(nm.M(18.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setInputType(524289);
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setGravity(19);
        editTextBoldCursor.setOnEditorActionListener(new i(editTextBoldCursor, b));
        frameLayout.addView(editTextBoldCursor, euh.d(-1, -1.0f, ex7.D1, 52.0f, 0.0f, 40.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.miniplayer_close);
        imageView2.setColorFilter(q1, mode);
        imageView2.setBackground(yle.d0(yle.q1(0.12f, u0), 1, -1));
        imageView2.setContentDescription(fj6.M0(2131752022, null));
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new j(editTextBoldCursor, (byte) 2));
        frameLayout.addView(imageView2, euh.d(32, 32.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        j.addView(frameLayout, euh.o(-1, 48));
        View view2 = new View(context);
        view2.setBackgroundColor(yle.u0(yle.X6, resourceProvider));
        j.addView(view2, new LinearLayout.LayoutParams(-1, 1));
        cm3 cm3Var = new cm3(context, (byte) 4);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        cm3Var.addView(linearLayout);
        j.addView(cm3Var, euh.l(1.0f, -1, 0));
        ay6 ay6Var = new ay6(linearLayout, editTextBoldCursor, str, z, hashSet, K, resourceProvider, uv7Var, (byte) 5);
        ay6Var.run();
        editTextBoldCursor.addTextChangedListener(new oo2(imageView2, ay6Var, cm3Var));
        K.p = new pj7(editTextBoldCursor, z, ubfVar, hashSet);
        int M2 = nm.M(384.0f);
        if (z2) {
            M2 = Math.min(M2, i2);
        } else if (!z) {
            int[] iArr3 = new int[2];
            view.getLocationOnScreen(iArr3);
            Rect rect2 = new Rect();
            view.getWindowVisibleDisplayFrame(rect2);
            M2 = Math.max(nm.M(144.0f), Math.min(M2, (rect2.bottom - nm.M(f)) - (nm.M(6.0f) + (nm.M(2.0f) + (view.getHeight() + iArr3[1])))));
        }
        K.r(j, new LinearLayout.LayoutParams(nm.M(220.0f), M2));
        K.c0();
        j.getViewTreeObserver().addOnGlobalLayoutListener(new fv7(j, new int[]{TLObject.FLAG_31, 0}, M2, Math.min(M2, nm.M(216.0f) + nm.M(48.0f) + 1), new ValueAnimator[1], new float[]{0.0f, M2}, K));
    }
}
