// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zi(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[Catch: Exception -> 0x0172, TRY_LEAVE, TryCatch #10 {Exception -> 0x0172, blocks: (B:37:0x0112, B:39:0x0118, B:43:0x015e, B:42:0x0157, B:49:0x014f, B:47:0x012a), top: B:36:0x0112, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        upc upcVar;
        String sb;
        lr5 lr5Var;
        lr5 lr5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        upc upcVar2 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                an3 an3Var = (an3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    dz7.n(t9f.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (v41.a(an3Var)) {
                    v41.z(an3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                l lVar = (l) this.b;
                String str3 = (String) this.c;
                ay ayVar = lVar.O;
                if (lVar.P == null || lVar.y0[0].c.I == null) {
                    return;
                }
                if (i != 0) {
                    if (i != 1 || str3 == null) {
                        return;
                    }
                    if (str3.startsWith("mailto:")) {
                        str3 = str3.substring(7);
                    } else if (str3.startsWith("tel:")) {
                        str3 = str3.substring(4);
                    }
                    nm.g(str3);
                    return;
                }
                int lastIndexOf = str3.lastIndexOf(35);
                if (lastIndexOf != -1) {
                    boolean isEmpty = TextUtils.isEmpty(lVar.y0[0].c.I.cached_page.url);
                    k[] kVarArr = lVar.y0;
                    String lowerCase = !isEmpty ? kVarArr[0].c.I.cached_page.url.toLowerCase() : kVarArr[0].c.I.url.toLowerCase();
                    try {
                        str = URLDecoder.decode(str3.substring(lastIndexOf + 1), "UTF-8");
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (str3.toLowerCase().contains(lowerCase)) {
                        if (!TextUtils.isEmpty(str)) {
                            lVar.T(str, true);
                            return;
                        }
                        xb6 xb6Var = lVar.y0[0].d;
                        if (ayVar != null) {
                            i2 = nm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        xb6Var.g1(i3, i2);
                        lVar.j(null);
                        return;
                    }
                }
                f21.u(lVar.P, str3);
                return;
            case 2:
                eh1 eh1Var = (eh1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    f21.q(eh1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    nm.g(str4);
                    return;
                }
                return;
            case 3:
                yv1 yv1Var = (yv1) this.b;
                String str5 = (String) this.c;
                nm.g(str5);
                v41.b0(yv1Var).i(fj6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((z53) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                be3 be3Var = (be3) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    vl4 vl4Var = ((sl4) be3Var.b).w;
                    SpannableStringBuilder[] spannableStringBuilderArr = vl4.w0;
                    vl4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        nm.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                tf5 tf5Var = (tf5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                og5 og5Var = tf5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    og5Var.m5 = num;
                    og5Var.H1(true, true);
                    og5Var.m5 = null;
                    nm.h3(new l23((Object) tf5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                mb8 mb8Var = (mb8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                mb8Var.getClass();
                upc upcVar3 = new upc();
                jqc jqcVar = (jqc) arrayList3.get(i);
                upcVar3.type = jqcVar;
                if (!mb8.w1(jqcVar)) {
                    if (mb8.v1(upcVar3.type)) {
                        upcVar = new upc();
                        upcVar.type = jqc.a;
                    }
                    mb8Var.P1(upcVar3, upcVar2, new ArrayList(), upcVar2 != null);
                    return;
                }
                upcVar3.selfie_required = true;
                upcVar3.translation_required = true;
                upcVar = new upc();
                upcVar.type = jqc.r;
                upcVar2 = upcVar3;
                upcVar3 = upcVar;
                mb8Var.P1(upcVar3, upcVar2, new ArrayList(), upcVar2 != null);
                return;
            case 8:
                rh8 rh8Var = (rh8) this.b;
                mm mmVar = (mm) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", mmVar.c(false)));
                        if (nm.H3()) {
                            Toast.makeText(rh8Var.r1.getParentActivity(), fj6.M0(2131743609, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((m09) this.b).a((Context) this.c, i);
                return;
            case 10:
                jz9 jz9Var = (jz9) this.b;
                switch (((yu9) this.c).a) {
                    case 3:
                        djg.b.b(i == 0 ? gz9.b : gz9.c);
                        break;
                    case 4:
                        djg.c.b(dz9.values()[i]);
                        break;
                    case 5:
                        djg.d.b(i == 0 ? ez9.b : ez9.c);
                        break;
                    default:
                        ly5 ly5Var = djg.e;
                        int i6 = jz9.d[i];
                        synchronized (ly5Var) {
                            ly5Var.b = i6;
                            ly5Var.a = true;
                            ama.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((t40) jz9Var.c).f();
                return;
            case 11:
                fja fjaVar = (fja) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new v41(fjaVar.c, null).i(fj6.M0(2131743609, null)).j();
                return;
            case 12:
                ana anaVar = (ana) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = anaVar.g;
                ArrayList arrayList5 = anaVar.c;
                if (i != 0) {
                    zma zmaVar = new zma();
                    zmaVar.a = i - 1;
                    zmaVar.b = arrayList4;
                    arrayList5.add(zmaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(zmaVar.a);
                    } else {
                        StringBuilder l = h50.l(string, "|");
                        l.append(zmaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = h50.l(sb, ",");
                        l2.append(Math.round(((yma) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((yma) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    zma zmaVar2 = (zma) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(zmaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < zmaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        yma ymaVar = (yma) zmaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(ymaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(ymaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((zmaVar2.c / anaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                xa8 xa8Var = (xa8) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    ((nsa) xa8Var.b).f1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    nm.g(str7);
                    return;
                }
                return;
            case 14:
                rua ruaVar = (rua) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = ruaVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                c0 c0Var = (c0) this.b;
                xle xleVar = (xle) this.c;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (xleVar.J == null) {
                            themeActivity.getMessagesController().O4(xleVar, null);
                            ex7.e().k(ex7.B4, xleVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + xleVar.J.slug;
                        themeActivity.showDialog(new noa(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            lr5Var = ((e) themeActivity).parentLayout;
                            if (lr5Var != null) {
                                yle.q(xleVar, true, false);
                                lr5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) lr5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), xleVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new yoe(xleVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = fj6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = fj6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(fj6.M0(2131751521, "Delete"), new hv9((Object) c0Var, (Object) xleVar, (byte) 18));
                            alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                            ze zeVar = alertDialog$Builder.a;
                            themeActivity.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (xleVar.b == null && xleVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = yle.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(y3i.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        o0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(o0);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            ug4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(nm.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            ug4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = xleVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(pg4.B(4), pg4.s(str2));
                            if (nm.E(o0, file)) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream2.close();
                                throw th;
                            } catch (Exception e5) {
                                ug4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = xleVar.d;
                        o0 = str9 != null ? yle.o0(str9) : new File(xleVar.b);
                    }
                    str2 = xleVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(pg4.B(4), pg4.s(str2));
                    try {
                        if (nm.E(o0, file)) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/xml");
                        if (Build.VERSION.SDK_INT >= 24) {
                            try {
                                Activity parentActivity2 = themeActivity.getParentActivity();
                                StringBuilder sb4 = new StringBuilder();
                                a.d();
                                sb4.append("org.telegram.messenger.beta");
                                sb4.append(".provider");
                                intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity2, sb4.toString(), file));
                                intent.setFlags(1);
                            } catch (Exception unused2) {
                                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                            }
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        themeActivity.startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744982, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        ug4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ zi(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
