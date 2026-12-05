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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    /* JADX WARN: Removed duplicated region for block: B:177:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #5 {Exception -> 0x017a, blocks: (B:39:0x0118, B:41:0x011e, B:45:0x0166, B:44:0x015f, B:51:0x0157, B:49:0x0132), top: B:38:0x0118, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00dc -> B:27:0x00fd). Please report as a decompilation issue!!! */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        String sb;
        zo5 zo5Var;
        zo5 zo5Var2;
        File p0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                rl3 rl3Var = (rl3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    qv7.n(nic.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                int i6 = i4;
                if (c41.a(rl3Var)) {
                    c41.z(rl3Var, i6, 0, null).j();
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
                        g96 g96Var = oVar.v0[0].d;
                        if (fxVar != null) {
                            i2 = pl.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        g96Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                l11.u(oVar.M, str3);
                return;
            case 2:
                pg1 pg1Var = (pg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    l11.q(pg1Var.a.n.getParentActivity(), str4, true);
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
                bw1 bw1Var = (bw1) this.b;
                String str5 = (String) this.c;
                pl.g(str5);
                c41.b0(bw1Var).i(ag6.a0(null, null, 2131750841, str5)).j();
                return;
            case 4:
                ((a63) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                ak4 ak4Var = (ak4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    ek4 ek4Var = ak4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
                    ek4Var.g(str6);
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
                oc5 oc5Var = (oc5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                nd5 nd5Var = oc5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    nd5Var.j5 = num;
                    nd5Var.G1(true, true);
                    nd5Var.j5 = null;
                    pl.e3(new en3((Object) oc5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                k78 k78Var = (k78) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                k78Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!k78.o1(tL_secureRequiredType.type)) {
                    if (k78.n1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    k78Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                k78Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                zd8 zd8Var = (zd8) this.b;
                ol olVar = (ol) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", olVar.c(false)));
                        if (pl.E3()) {
                            Toast.makeText(zd8Var.o1.getParentActivity(), ag6.M0(2131743788, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((uw8) this.b).a((Context) this.c, i);
                return;
            case 10:
                bw9 bw9Var = (bw9) this.b;
                ((aw9) this.c).a(i);
                ((my0) bw9Var.c).f();
                return;
            case 11:
                zfa zfaVar = (zfa) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new c41(zfaVar.c, null).i(ag6.M0(2131743788, null)).j();
                return;
            case 12:
                sja sjaVar = (sja) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = sjaVar.g;
                ArrayList arrayList5 = sjaVar.c;
                if (i != 0) {
                    rja rjaVar = new rja();
                    rjaVar.a = i - 1;
                    rjaVar.b = arrayList4;
                    arrayList5.add(rjaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(rjaVar.a);
                    } else {
                        StringBuilder l = a10.l(string, "|");
                        l.append(rjaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = a10.l(sb, ",");
                        l2.append(Math.round(((qja) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((qja) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    rja rjaVar2 = (rja) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(rjaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < rjaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        qja qjaVar = (qja) rjaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(qjaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(qjaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((rjaVar2.c / sjaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                goa goaVar = (goa) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    goaVar.a.c1(str7);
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
                kvb kvbVar = (kvb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (kvbVar.G == null) {
                            themeActivity.getMessagesController().K4(kvbVar, null);
                            rt7.e().k(rt7.x4, kvbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + kvbVar.G.slug;
                        themeActivity.showDialog(new fla(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            zo5Var = ((e) themeActivity).parentLayout;
                            if (zo5Var != null) {
                                lvb.t(kvbVar, true, false);
                                zo5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) zo5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), kvbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new lyb(kvbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = ag6.M0(2131751441, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = ag6.M0(2131751442, "DeleteThemeAlert");
                            alertDialog$Builder.j(ag6.M0(2131751555, "Delete"), new q3a(f0Var, kvbVar, (byte) 12));
                            alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                            qd qdVar = alertDialog$Builder.a;
                            themeActivity.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (kvbVar.b == null && kvbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = lvb.hm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(s8f.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        p0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(p0);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Exception e3) {
                            ef4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(pl.i1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            ef4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = kvbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(ze4.A(4), ze4.r(str2));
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
                                ef4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = kvbVar.d;
                        p0 = str9 != null ? lvb.p0(str9) : new File(kvbVar.b);
                    }
                    str2 = kvbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(ze4.A(4), ze4.r(str2));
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, ag6.M0(2131745131, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        ef4.g(e6, true);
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
