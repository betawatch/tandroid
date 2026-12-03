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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[Catch: Exception -> 0x0172, TRY_LEAVE, TryCatch #12 {Exception -> 0x0172, blocks: (B:37:0x0112, B:39:0x0118, B:43:0x015e, B:42:0x0157, B:49:0x014f, B:47:0x012a), top: B:36:0x0112, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        String sb;
        so5 so5Var;
        so5 so5Var2;
        File p0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                sl3 sl3Var = (sl3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    fu7.n(ygc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (c41.a(sl3Var)) {
                    c41.z(sl3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                fx fxVar = oVar.L;
                if (oVar.M == null || oVar.v0[0].c.F == null) {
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
                    pl.g(str3);
                    return;
                }
                int lastIndexOf = str3.lastIndexOf(35);
                if (lastIndexOf != -1) {
                    boolean isEmpty = TextUtils.isEmpty(oVar.v0[0].c.F.cached_page.url);
                    m[] mVarArr = oVar.v0;
                    String lowerCase = !isEmpty ? mVarArr[0].c.F.cached_page.url.toLowerCase() : mVarArr[0].c.F.url.toLowerCase();
                    try {
                        str = URLDecoder.decode(str3.substring(lastIndexOf + 1), "UTF-8");
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (str3.toLowerCase().contains(lowerCase)) {
                        if (!TextUtils.isEmpty(str)) {
                            oVar.T(str, true);
                            return;
                        }
                        w86 w86Var = oVar.v0[0].d;
                        if (fxVar != null) {
                            i2 = pl.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        w86Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                l11.u(oVar.M, str3);
                return;
            case 2:
                qg1 qg1Var = (qg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    l11.q(qg1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    pl.g(str4);
                    return;
                }
                return;
            case 3:
                cw1 cw1Var = (cw1) this.b;
                String str5 = (String) this.c;
                pl.g(str5);
                c41.b0(cw1Var).i(qf6.a0(null, null, 2131750841, str5)).j();
                return;
            case 4:
                ((b63) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                qj4 qj4Var = (qj4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    uj4 uj4Var = qj4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
                    uj4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        pl.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                gc5 gc5Var = (gc5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                fd5 fd5Var = gc5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    fd5Var.j5 = num;
                    fd5Var.G1(true, true);
                    fd5Var.j5 = null;
                    pl.e3(new fn3((Object) gc5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                b68 b68Var = (b68) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                b68Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!b68.o1(tL_secureRequiredType.type)) {
                    if (b68.n1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    b68Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                b68Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                rc8 rc8Var = (rc8) this.b;
                ol olVar = (ol) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", olVar.c(false)));
                        if (pl.E3()) {
                            Toast.makeText(rc8Var.o1.getParentActivity(), qf6.M0(2131743830, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((nv8) this.b).a((Context) this.c, i);
                return;
            case 10:
                uu9 uu9Var = (uu9) this.b;
                switch (((zf8) this.c).a) {
                    case 24:
                        kod.d.b(i == 0 ? ru9.b : ru9.c);
                        break;
                    case 25:
                        kod.e.b(nu9.values()[i]);
                        break;
                    case 26:
                        kod.f.b(i == 0 ? ou9.b : ou9.c);
                        break;
                    default:
                        gv5 gv5Var = kod.g;
                        int i6 = uu9.d[i];
                        synchronized (gv5Var) {
                            gv5Var.b = i6;
                            gv5Var.a = true;
                            mha.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((my0) uu9Var.c).f();
                return;
            case 11:
                sea seaVar = (sea) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new c41(seaVar.c, null).i(qf6.M0(2131743830, null)).j();
                return;
            case 12:
                lia liaVar = (lia) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = liaVar.g;
                ArrayList arrayList5 = liaVar.c;
                if (i != 0) {
                    kia kiaVar = new kia();
                    kiaVar.a = i - 1;
                    kiaVar.b = arrayList4;
                    arrayList5.add(kiaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(kiaVar.a);
                    } else {
                        StringBuilder l = a10.l(string, "|");
                        l.append(kiaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = a10.l(sb, ",");
                        l2.append(Math.round(((jia) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((jia) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    kia kiaVar2 = (kia) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(kiaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < kiaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        jia jiaVar = (jia) kiaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(jiaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(jiaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((kiaVar2.c / liaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                yma ymaVar = (yma) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    ymaVar.a.c1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    pl.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                vtb vtbVar = (vtb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (vtbVar.G == null) {
                            themeActivity.getMessagesController().K4(vtbVar, null);
                            es7.e().k(es7.v4, vtbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + vtbVar.G.slug;
                        themeActivity.showDialog(new zja(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            so5Var = ((e) themeActivity).parentLayout;
                            if (so5Var != null) {
                                wtb.t(vtbVar, true, false);
                                so5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) so5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), vtbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new uwb(vtbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = qf6.M0(2131751441, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = qf6.M0(2131751442, "DeleteThemeAlert");
                            alertDialog$Builder.j(qf6.M0(2131751555, "Delete"), new k2a(f0Var, vtbVar, (byte) 12));
                            alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                            qd qdVar = alertDialog$Builder.a;
                            themeActivity.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (vtbVar.b == null && vtbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = wtb.hm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(y6f.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        p0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(p0);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(pl.i1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            ve4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = vtbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(qe4.A(4), qe4.r(str2));
                            if (pl.E(p0, file)) {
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
                                ve4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = vtbVar.d;
                        p0 = str9 != null ? wtb.p0(str9) : new File(vtbVar.b);
                    }
                    str2 = vtbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(qe4.A(4), qe4.r(str2));
                    try {
                        if (pl.E(p0, file)) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/xml");
                        if (Build.VERSION.SDK_INT >= 24) {
                            try {
                                Activity parentActivity = themeActivity.getParentActivity();
                                StringBuilder sb4 = new StringBuilder();
                                a.d();
                                sb4.append("org.telegram.messenger.beta");
                                sb4.append(".provider");
                                intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb4.toString(), file));
                                intent.setFlags(1);
                            } catch (Exception unused4) {
                                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                            }
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        themeActivity.startActivityForResult(Intent.createChooser(intent, qf6.M0(2131745171, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        ve4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ wh(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
