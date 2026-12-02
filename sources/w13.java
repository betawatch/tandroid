// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class w13 {
    public static boolean a(String str, String str2) {
        return str.length() >= str2.length() && str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static String b(TreeSet treeSet) {
        ArrayList arrayList = new ArrayList(treeSet.size());
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!"gay".equalsIgnoreCase(str)) {
                arrayList.add(str);
            }
        }
        Collections.sort(arrayList);
        String str2 = "";
        int i = 0;
        while (i < arrayList.size()) {
            String k = m00.k(new StringBuilder("'"), (String) arrayList.get(i), "'");
            str2 = i == 0 ? k : i == arrayList.size() - 1 ? ue6.a0(null, null, 2131751676, str2, k) : ue6.a0(null, null, 2131751678, str2, k);
            i++;
        }
        return str2;
    }

    public static String c(String str, TreeSet treeSet) {
        String str2 = null;
        if (a(str, "bot")) {
            return null;
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!TextUtils.isEmpty(str3) && a(str, str3) && (str2 == null || str3.length() > str2.length())) {
                str2 = str3;
            }
        }
        return str2;
    }

    public static CharSequence d(int i, String str, TreeSet treeSet, String str2, yd ydVar, atb atbVar) {
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            upperCase.getClass();
            switch (upperCase) {
                case "OWNER_USERNAMES_LIMIT_EXCEEDED":
                    return ue6.a0(null, null, 2131751682, Integer.valueOf(fg7.s1(i).l4.Y.f()), b(treeSet));
                case "PREMIUM_ACCOUNT_REQUIRED":
                    String c = c(str, treeSet);
                    return gl.N2(c == null ? ue6.M0(2131751680, null) : ue6.a0(null, null, 2131751681, c), etb.Xc, atbVar, ydVar, false);
                case "ADDITIONAL_USERNAME_SUFFIX_MISSING":
                    return ue6.a0(null, null, 2131751679, b(treeSet));
                case "USERNAME_INVALID":
                    return ue6.M0(2131743298, null);
                case "USERNAME_PURCHASE_AVAILABLE":
                case "USERNAME_OCCUPIED":
                    return ue6.M0(2131743300, null);
                case "BOT_USERNAMES_LIMIT_EXCEEDED":
                    return ue6.M0(2131751685, null);
            }
        }
        return null;
    }

    public static void e(Context context, int i, TLRPC.User user, TLRPC.TL_requestPeerTypeCreateBot tL_requestPeerTypeCreateBot, boolean z, vhc vhcVar, atb atbVar, p31 p31Var) {
        String str;
        int[] iArr;
        hv3 hv3Var;
        Object N2;
        p31 p31Var2;
        if (!user.bot_can_manage_bots) {
            if (p31Var == null) {
                e S = LaunchActivity.S();
                if (S == null) {
                    vhcVar.a(null);
                    return;
                }
                p31Var2 = p31.b0(S);
            } else {
                p31Var2 = p31Var;
            }
            p31Var2.Q(R.raw.error, 36, gl.M2(etb.v0(etb.xj, atbVar), ue6.a0(null, null, 2131751687, TextUtils.isEmpty(rgc.p(user)) ? rgc.r(user) : "@" + rgc.p(user)))).j();
            vhcVar.a(null);
            return;
        }
        TreeSet treeSet = new TreeSet();
        Set<String> set = fg7.s1(i).l4.u0.f;
        if (set != null) {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2)) {
                    treeSet.add(str2.toLowerCase(Locale.US));
                }
            }
        }
        treeSet.remove("bot");
        yx0 h = nm9.h(1, atbVar, context, true);
        v13 v13Var = new v13(context);
        v13Var.setClipChildren(false);
        v13Var.setClipToPadding(false);
        v13Var.setOrientation(1);
        h.N = v13Var;
        ne0 ne0Var = new ne0(context);
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.q(user);
        ne0Var.g(user, bc0Var);
        ne0Var.setRoundRadius(gl.M(40.0f));
        v13Var.addView(ne0Var, vxe.t(80, 80, 49, 0, 22, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        int i2 = etb.G6;
        cub.X(textView, i2, atbVar);
        et2.q(20.0f, 1, 2131751688, textView, null);
        textView.setGravity(17);
        v13Var.addView(textView, vxe.t(-1, -2, 55, 16, 0, 16, 5));
        TextView textView2 = new TextView(context);
        cub.X(textView2, i2, atbVar);
        textView2.setTextSize(1, 14.0f);
        String a0 = ue6.a0(null, null, 2131751689, rgc.r(user));
        int i3 = etb.Xc;
        textView2.setText(gl.N2(a0, i3, atbVar, null, true));
        textView2.setGravity(17);
        v13Var.addView(textView2, vxe.t(-1, -2, 55, 16, 0, 16, 22));
        hv3 hv3Var2 = new hv3(context, ue6.M0(2131751691, null), false, false, -1, atbVar);
        hv3Var2.d.setImeOptions(5);
        int M = gl.M(16.0f);
        int i4 = etb.d6;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i4, atbVar));
        ytb M2 = cub.M(i4);
        hv3Var2.setBackground(b0);
        cub.j(hv3Var2, b0, M2, null, atbVar);
        hv3Var2.setText(tL_requestPeerTypeCreateBot.suggested_name);
        v13Var.addView(hv3Var2, vxe.t(-1, -2, 55, 12, 0, 12, 0));
        nqb nqbVar = new nqb(context, atbVar);
        nqbVar.setText(ue6.M0(2131751690, null));
        v13Var.addView(nqbVar, vxe.t(-1, -2, 55, 9, 0, 9, 0));
        hv3 hv3Var3 = new hv3(context, ue6.M0(2131751686, null), false, false, 32, atbVar);
        LinearLayout i5 = nm9.i(context, 0);
        hv3Var3.removeView(hv3Var3.d);
        cub.A(hv3Var3.d, etb.H6, atbVar);
        hv3Var3.d.setPadding(0, gl.M(15.0f), gl.M(63.0f), gl.M(15.0f));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 17.0f);
        textView3.setText("@");
        cub.X(textView3, i2, atbVar);
        textView3.setGravity(17);
        textView3.setPadding(0, gl.M(15.0f), 0, gl.M(15.0f));
        i5.addView(textView3, vxe.k(21.0f, -1.0f, 0.0f, 0.0f, -2, -1));
        i5.addView(hv3Var3.d, vxe.q(0, -1, 119.0f, 1, 0, 0, 0, 0));
        hv3Var3.addView(i5, vxe.c(-1.0f, -1));
        Drawable b02 = etb.b0(gl.M(16.0f), etb.v0(i4, atbVar));
        ytb M3 = cub.M(i4);
        hv3Var3.setBackground(b02);
        cub.j(hv3Var3, b02, M3, null, atbVar);
        hv3Var3.d.setImeOptions(6);
        hv3Var3.d.setInputType(or7.a2);
        hv3Var3.d.setSingleLine(true);
        String str3 = tL_requestPeerTypeCreateBot.suggested_username;
        if (str3 != null) {
            str3 = str3.trim();
        }
        hv3Var3.setText(str3);
        v13Var.addView(hv3Var3, vxe.t(-1, -2, 55, 12, 0, 12, 0));
        hv3Var2.d.setOnEditorActionListener(new j(hv3Var3, (byte) 10));
        nqb nqbVar2 = new nqb(context, atbVar);
        v13Var.addView(nqbVar2, vxe.t(-1, -2, 55, 9, 0, 9, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        String str4 = str3;
        linearLayout.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        linearLayout.setClipToPadding(false);
        v13Var.addView(linearLayout, vxe.o(-1, -2));
        o51 o51Var = new o51(atbVar, context, true);
        o51Var.setRoundRadius(24);
        o51Var.e();
        o51Var.setColor(etb.p1(0.1f, etb.v0(i2, atbVar)));
        if (o51Var.getBackground() != null) {
            Drawable background = o51Var.getBackground();
            ytb K = cub.K(0.1f, i2);
            o51Var.setBackground(background);
            str = null;
            cub.j(o51Var, background, K, null, atbVar);
        } else {
            str = null;
        }
        o51Var.setText(ue6.M0(2131752562, str));
        linearLayout.addView(o51Var, vxe.q(0, 48, 119.0f, 1, 0, 0, 5, 0));
        o51 i6 = psb.i(24, atbVar, context, true);
        i6.setText(ue6.M0(2131751698, null));
        linearLayout.addView(i6, vxe.q(0, 48, 119.0f, 1, 5, 0, 0, 0));
        h.R0 = false;
        h.O0 = true;
        h.n = true;
        h.p0(etb.a7);
        h.G();
        new WeakReference(h);
        boolean[] zArr = new boolean[1];
        boolean[] zArr2 = new boolean[1];
        String[] strArr = new String[1];
        int[] iArr2 = {-1};
        int[] iArr3 = {-1};
        int[] iArr4 = new int[1];
        Runnable[] runnableArr = new Runnable[1];
        int[] iArr5 = {4};
        yd ydVar = new yd(h, i, (byte) 29);
        String b = b(treeSet);
        if (TextUtils.isEmpty(b)) {
            N2 = ue6.M0(2131751683, null);
            iArr = iArr5;
            hv3Var = hv3Var2;
        } else {
            iArr = iArr5;
            hv3Var = hv3Var2;
            N2 = gl.N2(ue6.a0(null, null, 2131751677, b), i3, atbVar, ydVar, false);
        }
        kw2 kw2Var = new kw2(nqbVar2, N2, atbVar, (byte) 2);
        ks6 ks6Var = new ks6(iArr4, runnableArr, iArr3, i, (byte) 19);
        fw2 fw2Var = new fw2(hv3Var3, treeSet, (byte) 8);
        s13 s13Var = new s13(zArr2, iArr2, ks6Var, strArr, i6, hv3Var3, treeSet, kw2Var, nqbVar2, atbVar, iArr4, runnableArr, iArr3, i, ydVar, h);
        kw2Var.run();
        t13 t13Var = new t13(zArr2, iArr2, hv3Var3, treeSet, strArr, s13Var, hv3Var, iArr, ks6Var, i6, z, i, user, zArr, vhcVar, h, ydVar, atbVar, nqbVar2, context);
        hv3Var3.d.addTextChangedListener(new u13(fw2Var, s13Var));
        fw2Var.run();
        if (!TextUtils.isEmpty(str4)) {
            s13Var.run();
        }
        hv3Var3.d.setOnEditorActionListener(new j(t13Var, (byte) 11));
        o51Var.setOnClickListener(new qg(h, (byte) 5));
        i6.setEnabled(false);
        i6.setOnClickListener(new f91(t13Var, (byte) 22));
        h.setOnDismissListener(new r13(zArr2, ks6Var, zArr, vhcVar, iArr2, i));
        h.show();
    }
}
