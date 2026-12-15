// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class x37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x37(w57 w57Var, d47 d47Var, a37 a37Var, pq5 pq5Var) {
        this.a = (byte) 3;
        this.c = w57Var;
        this.b = d47Var;
        this.d = a37Var;
        this.e = pq5Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|1|2|3|(2:273|274)|5|7|8|9|(3:11|12|13)(1:269)|14|(1:266)(2:17|(38:19|(1:21)(1:263)|(1:262)(2:24|(34:26|(1:28)(1:258)|(1:257)(2:31|(30:33|(1:35)(1:254)|(1:253)(2:38|(25:40|41|(5:184|185|(2:187|(14:189|190|191|192|193|194|(1:240)(4:198|199|200|201)|202|(1:236)(5:206|207|208|209|210)|211|212|(5:216|217|218|219|220)|230|228))|247|228)(1:43)|44|45|46|(9:47|(7:49|50|(1:52)(1:61)|53|54|(2:56|57)(2:59|60)|58)(1:70)|62|63|64|65|66|67|68)|71|(1:182)(1:77)|78|(2:(2:107|(1:109))(1:82)|83)(2:(7:115|116|(1:118)(6:171|172|173|174|175|176)|119|(5:123|(2:125|(1:126))|130|(1:132)(1:169)|(3:134|135|(2:137|138)))|170|(0))(1:113)|114)|(1:85)|86|(1:88)|(1:90)|91|(1:93)|(1:95)|97|98|99|100|101|67|68))|(1:251)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(1:73)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:256)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:260)(1:261)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68))|(1:265)|(0)(0)|(0)|262|(0)(0)|(0)(0)|(0)|257|(0)|(0)(0)|(0)|253|(0)|252|41|(0)(0)|44|45|46|(10:47|(0)(0)|62|63|64|65|66|67|68|58)|71|(0)|182|78|(0)(0)|(0)|86|(0)|(0)|91|(0)|(0)|97|98|99|100|101|67|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x059d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x059f, code lost:
    
        bg4.g(r0, true);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0406 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3 A[Catch: all -> 0x05b8, TryCatch #15 {all -> 0x05b8, blocks: (B:13:0x00a0, B:17:0x00b0, B:21:0x00c3, B:24:0x00cd, B:28:0x00e3, B:31:0x00f1, B:35:0x0104, B:38:0x010e, B:41:0x0120, B:185:0x0128, B:187:0x0136, B:191:0x0143, B:194:0x0152, B:196:0x015c, B:198:0x0167, B:201:0x0177, B:202:0x017e, B:204:0x0186, B:206:0x0192, B:209:0x01a4, B:212:0x01b5, B:214:0x01bd, B:216:0x01c9, B:219:0x01d8, B:227:0x0202, B:45:0x021a), top: B:12:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3 A[Catch: all -> 0x05b8, TryCatch #15 {all -> 0x05b8, blocks: (B:13:0x00a0, B:17:0x00b0, B:21:0x00c3, B:24:0x00cd, B:28:0x00e3, B:31:0x00f1, B:35:0x0104, B:38:0x010e, B:41:0x0120, B:185:0x0128, B:187:0x0136, B:191:0x0143, B:194:0x0152, B:196:0x015c, B:198:0x0167, B:201:0x0177, B:202:0x017e, B:204:0x0186, B:206:0x0192, B:209:0x01a4, B:212:0x01b5, B:214:0x01bd, B:216:0x01c9, B:219:0x01d8, B:227:0x0202, B:45:0x021a), top: B:12:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104 A[Catch: all -> 0x05b8, TryCatch #15 {all -> 0x05b8, blocks: (B:13:0x00a0, B:17:0x00b0, B:21:0x00c3, B:24:0x00cd, B:28:0x00e3, B:31:0x00f1, B:35:0x0104, B:38:0x010e, B:41:0x0120, B:185:0x0128, B:187:0x0136, B:191:0x0143, B:194:0x0152, B:196:0x015c, B:198:0x0167, B:201:0x0177, B:202:0x017e, B:204:0x0186, B:206:0x0192, B:209:0x01a4, B:212:0x01b5, B:214:0x01bd, B:216:0x01c9, B:219:0x01d8, B:227:0x0202, B:45:0x021a), top: B:12:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x029a A[EDGE_INSN: B:70:0x029a->B:71:0x029a BREAK  A[LOOP:0: B:47:0x0272->B:58:0x0290], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a3 A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0415 A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x044d A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x046b A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0510 A[Catch: all -> 0x05b5, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0533 A[Catch: all -> 0x05b5, TRY_LEAVE, TryCatch #14 {all -> 0x05b5, blocks: (B:50:0x0276, B:54:0x0284, B:58:0x0290, B:71:0x029a, B:73:0x02a3, B:75:0x02ab, B:77:0x02b3, B:82:0x02bf, B:83:0x02e8, B:85:0x0415, B:86:0x0436, B:88:0x044d, B:90:0x046b, B:91:0x0490, B:93:0x0510, B:95:0x0533, B:107:0x02c5, B:109:0x02d8, B:111:0x0301, B:138:0x03e7, B:142:0x03ed, B:153:0x040f, B:150:0x0406), top: B:49:0x0276, inners: #5, #22 }] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.nio.channels.FileChannel] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r7v18, types: [xn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ?? r10;
        lj7 lj7Var;
        byb bybVar;
        String str;
        String str2;
        boolean z;
        String str3;
        String[] strArr;
        SparseIntArray R0;
        int i;
        Bitmap a;
        Canvas canvas;
        Paint paint;
        int F0;
        int F02;
        int F03;
        int F04;
        int F05;
        int F06;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String[] strArr2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        String queryParameter;
        int i24;
        Drawable mutate;
        Drawable mutate2;
        Drawable mutate3;
        Drawable mutate4;
        int i25;
        z97[] z97VarArr;
        int i26;
        int i27;
        Bitmap bitmap;
        FileInputStream fileInputStream;
        File file;
        boolean z2;
        int i28;
        Bitmap decodeStream;
        int i29;
        ColorDrawable colorDrawable;
        x5d d;
        lj7 lj7Var2 = (lj7) this.b;
        String str4 = (String) this.c;
        ayb aybVar = (ayb) this.d;
        byb bybVar2 = (byb) this.e;
        int i30 = cyb.a;
        try {
            strArr = new String[1];
            R0 = cyb.R0(new File(str4), null, strArr);
            if (aybVar != null) {
                try {
                    cyb.D(R0, aybVar.b);
                } catch (Throwable th) {
                    th = th;
                    str3 = null;
                    z = true;
                    lj7Var = lj7Var2;
                    bybVar = bybVar2;
                }
            }
            i = cyb.cm.get(cyb.a5, -1);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            a = zd1.a(560, 678);
            canvas = new Canvas(a);
            paint = new Paint();
            F0 = cyb.F0(R0, cyb.m8);
            F02 = cyb.F0(R0, cyb.p8);
            try {
                F03 = cyb.F0(R0, cyb.De);
                F04 = cyb.F0(R0, cyb.Ie);
                F05 = cyb.F0(R0, cyb.la);
                F06 = cyb.F0(R0, cyb.lb);
                R0.get(cyb.ob);
                int i31 = R0.get(cyb.ye);
                i2 = R0.get(cyb.ze);
                i3 = i31;
                i4 = R0.get(cyb.Ae);
                i5 = R0.get(cyb.Be);
                if (aybVar != null) {
                    lj7Var = lj7Var2;
                    i6 = 0;
                    try {
                        i7 = (int) aybVar.j;
                    } catch (Throwable th2) {
                        th = th2;
                        bybVar = bybVar2;
                        r10 = 0;
                        z = true;
                        str3 = r10;
                        bg4.g(th, z);
                        str2 = str3;
                        str = str2;
                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                    }
                } else {
                    lj7Var = lj7Var2;
                    i6 = 0;
                    i7 = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                lj7Var = lj7Var2;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = 0;
            lj7Var = lj7Var2;
            bybVar = bybVar2;
        }
        if (i7 != 0 || aybVar == null) {
            i8 = i7;
        } else {
            i8 = i7;
            if (aybVar.j != 0) {
                i3 = i6;
                i9 = aybVar == null ? (int) aybVar.k : i6;
                if (i9 == 0 || aybVar == null) {
                    i10 = i9;
                } else {
                    i10 = i9;
                    if (aybVar.k != 0) {
                        i11 = i6;
                        if (aybVar != null) {
                            i12 = i11;
                            i13 = (int) aybVar.l;
                        } else {
                            i12 = i11;
                            i13 = i6;
                        }
                        if (i13 == 0 || aybVar == null) {
                            i14 = i13;
                        } else {
                            i14 = i13;
                            if (aybVar.l != 0) {
                                i4 = i6;
                                i15 = aybVar == null ? (int) aybVar.m : i6;
                                if (i15 == 0 || aybVar == null) {
                                    i16 = i15;
                                } else {
                                    i16 = i15;
                                    if (aybVar.m != 0) {
                                        i17 = i6;
                                        if (TextUtils.isEmpty(strArr[i6])) {
                                            i18 = i17;
                                            strArr2 = strArr;
                                            i19 = F03;
                                            i22 = i3;
                                            i23 = i4;
                                            i21 = i12;
                                        } else {
                                            try {
                                                queryParameter = Uri.parse(strArr[i6]).getQueryParameter("bg_color");
                                            } catch (Exception e) {
                                                e = e;
                                                i18 = i17;
                                                strArr2 = strArr;
                                            }
                                            if (aybVar != null) {
                                                if (!TextUtils.isEmpty(queryParameter)) {
                                                    i18 = i17;
                                                    strArr2 = strArr;
                                                    try {
                                                        int parseInt = Integer.parseInt(queryParameter.substring(i6, 6), 16) | (-16777216);
                                                        try {
                                                            aybVar.j = parseInt;
                                                            if (queryParameter.length() < 13 || !bm.T1(queryParameter.charAt(6))) {
                                                                i24 = parseInt;
                                                                i20 = i12;
                                                            } else {
                                                                i20 = Integer.parseInt(queryParameter.substring(7, 13), 16) | (-16777216);
                                                                i24 = parseInt;
                                                                try {
                                                                    aybVar.k = i20;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    i19 = F03;
                                                                    i3 = i24;
                                                                    bg4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i32 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    cyb.A1(F02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    cyb.A1(F02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    cyb.A1(F04, mutate3);
                                                                    int i33 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    cyb.A1(F04, mutate4);
                                                                    i25 = 2;
                                                                    z97VarArr = new z97[2];
                                                                    bybVar = bybVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i34 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        bg4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                                        cyb.A1(r27 == 0 ? F05 : F06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i34;
                                                                        z97VarArr = r33;
                                                                    }
                                                                    z97[] z97VarArr2 = z97VarArr;
                                                                    RectF rectF = new RectF();
                                                                    if (aybVar != null) {
                                                                    }
                                                                    if (i22 != 0) {
                                                                    }
                                                                    if (!z2) {
                                                                    }
                                                                    paint.setColor(F0);
                                                                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                    if (mutate != null) {
                                                                    }
                                                                    if (mutate2 != null) {
                                                                    }
                                                                    z97VarArr2[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                                                    z97VarArr2[1].p(0, 560, 522);
                                                                    z97VarArr2[1].draw(canvas);
                                                                    z97VarArr2[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    z97VarArr2[1].p(430, 560, 522);
                                                                    z97VarArr2[1].draw(canvas);
                                                                    z97VarArr2[0].setBounds(20, rv7.t5, 399, 415);
                                                                    z97VarArr2[0].p(rv7.t5, 560, 522);
                                                                    z97VarArr2[0].draw(canvas);
                                                                    paint.setColor(i33);
                                                                    canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                    if (mutate3 != null) {
                                                                    }
                                                                    if (mutate4 != null) {
                                                                    }
                                                                    r10 = 0;
                                                                    r10 = 0;
                                                                    str2 = null;
                                                                    canvas.setBitmap(null);
                                                                    File file2 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2));
                                                                    goa.x();
                                                                    str = file2.getAbsolutePath();
                                                                    bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                                }
                                                            }
                                                            if (queryParameter.length() < 20 || !bm.T1(queryParameter.charAt(13))) {
                                                                i19 = F03;
                                                                i12 = i20;
                                                            } else {
                                                                int parseInt2 = Integer.parseInt(queryParameter.substring(14, 20), 16) | (-16777216);
                                                                i19 = F03;
                                                                i12 = i20;
                                                                try {
                                                                    aybVar.l = parseInt2;
                                                                    i4 = parseInt2;
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    i4 = parseInt2;
                                                                    i20 = i12;
                                                                    i3 = i24;
                                                                    bg4.g(e, true);
                                                                    i21 = i20;
                                                                    i22 = i3;
                                                                    i23 = i4;
                                                                    int i322 = i18;
                                                                    mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                    cyb.A1(F02, mutate);
                                                                    mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                    cyb.A1(F02, mutate2);
                                                                    mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                    cyb.A1(F04, mutate3);
                                                                    int i332 = i19;
                                                                    mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                    cyb.A1(F04, mutate4);
                                                                    i25 = 2;
                                                                    z97VarArr = new z97[2];
                                                                    bybVar = bybVar2;
                                                                    i26 = 0;
                                                                    while (true) {
                                                                        int i342 = i25;
                                                                        if (i26 >= i25) {
                                                                        }
                                                                        th = th;
                                                                        r10 = 0;
                                                                        z = true;
                                                                        str3 = r10;
                                                                        bg4.g(th, z);
                                                                        str2 = str3;
                                                                        str = str2;
                                                                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                                        cyb.A1(r27 == 0 ? F05 : F06, r10);
                                                                        i26 = r27 + 1;
                                                                        i25 = i342;
                                                                        z97VarArr = r33;
                                                                    }
                                                                    z97[] z97VarArr22 = z97VarArr;
                                                                    RectF rectF2 = new RectF();
                                                                    if (aybVar != null) {
                                                                    }
                                                                    if (i22 != 0) {
                                                                    }
                                                                    if (!z2) {
                                                                    }
                                                                    paint.setColor(F0);
                                                                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                    if (mutate != null) {
                                                                    }
                                                                    if (mutate2 != null) {
                                                                    }
                                                                    z97VarArr22[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                                                    z97VarArr22[1].p(0, 560, 522);
                                                                    z97VarArr22[1].draw(canvas);
                                                                    z97VarArr22[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                    z97VarArr22[1].p(430, 560, 522);
                                                                    z97VarArr22[1].draw(canvas);
                                                                    z97VarArr22[0].setBounds(20, rv7.t5, 399, 415);
                                                                    z97VarArr22[0].p(rv7.t5, 560, 522);
                                                                    z97VarArr22[0].draw(canvas);
                                                                    paint.setColor(i332);
                                                                    canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                    if (mutate3 != null) {
                                                                    }
                                                                    if (mutate4 != null) {
                                                                    }
                                                                    r10 = 0;
                                                                    r10 = 0;
                                                                    str2 = null;
                                                                    canvas.setBitmap(null);
                                                                    File file22 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22));
                                                                    goa.x();
                                                                    str = file22.getAbsolutePath();
                                                                    bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                                }
                                                            }
                                                            try {
                                                                if (queryParameter.length() == 27 && bm.T1(queryParameter.charAt(20))) {
                                                                    int parseInt3 = Integer.parseInt(queryParameter.substring(21), 16) | (-16777216);
                                                                    try {
                                                                        aybVar.m = parseInt3;
                                                                        i18 = parseInt3;
                                                                    } catch (Exception e4) {
                                                                        e = e4;
                                                                        i18 = parseInt3;
                                                                        i20 = i12;
                                                                        i3 = i24;
                                                                        bg4.g(e, true);
                                                                        i21 = i20;
                                                                        i22 = i3;
                                                                        i23 = i4;
                                                                        int i3222 = i18;
                                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                                        cyb.A1(F02, mutate);
                                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                                        cyb.A1(F02, mutate2);
                                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                                        cyb.A1(F04, mutate3);
                                                                        int i3322 = i19;
                                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                                        cyb.A1(F04, mutate4);
                                                                        i25 = 2;
                                                                        z97VarArr = new z97[2];
                                                                        bybVar = bybVar2;
                                                                        i26 = 0;
                                                                        while (true) {
                                                                            int i3422 = i25;
                                                                            if (i26 >= i25) {
                                                                            }
                                                                            th = th;
                                                                            r10 = 0;
                                                                            z = true;
                                                                            str3 = r10;
                                                                            bg4.g(th, z);
                                                                            str2 = str3;
                                                                            str = str2;
                                                                            bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                                            cyb.A1(r27 == 0 ? F05 : F06, r10);
                                                                            i26 = r27 + 1;
                                                                            i25 = i3422;
                                                                            z97VarArr = r33;
                                                                        }
                                                                        z97[] z97VarArr222 = z97VarArr;
                                                                        RectF rectF22 = new RectF();
                                                                        if (aybVar != null) {
                                                                        }
                                                                        if (i22 != 0) {
                                                                        }
                                                                        if (!z2) {
                                                                        }
                                                                        paint.setColor(F0);
                                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                        if (mutate != null) {
                                                                        }
                                                                        if (mutate2 != null) {
                                                                        }
                                                                        z97VarArr222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                                                        z97VarArr222[1].p(0, 560, 522);
                                                                        z97VarArr222[1].draw(canvas);
                                                                        z97VarArr222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        z97VarArr222[1].p(430, 560, 522);
                                                                        z97VarArr222[1].draw(canvas);
                                                                        z97VarArr222[0].setBounds(20, rv7.t5, 399, 415);
                                                                        z97VarArr222[0].p(rv7.t5, 560, 522);
                                                                        z97VarArr222[0].draw(canvas);
                                                                        paint.setColor(i3322);
                                                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                        if (mutate3 != null) {
                                                                        }
                                                                        if (mutate4 != null) {
                                                                        }
                                                                        r10 = 0;
                                                                        r10 = 0;
                                                                        str2 = null;
                                                                        canvas.setBitmap(null);
                                                                        File file222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222));
                                                                        goa.x();
                                                                        str = file222.getAbsolutePath();
                                                                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                                    }
                                                                }
                                                                i20 = i12;
                                                                i3 = i24;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            i24 = parseInt;
                                                            i19 = F03;
                                                        }
                                                    } catch (Exception e7) {
                                                        e = e7;
                                                        i19 = F03;
                                                        i20 = i12;
                                                        bg4.g(e, true);
                                                        i21 = i20;
                                                        i22 = i3;
                                                        i23 = i4;
                                                        int i32222 = i18;
                                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                                        cyb.A1(F02, mutate);
                                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                                        cyb.A1(F02, mutate2);
                                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                                        cyb.A1(F04, mutate3);
                                                        int i33222 = i19;
                                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                                        cyb.A1(F04, mutate4);
                                                        i25 = 2;
                                                        z97VarArr = new z97[2];
                                                        bybVar = bybVar2;
                                                        i26 = 0;
                                                        while (true) {
                                                            int i34222 = i25;
                                                            if (i26 >= i25) {
                                                            }
                                                            th = th;
                                                            r10 = 0;
                                                            z = true;
                                                            str3 = r10;
                                                            bg4.g(th, z);
                                                            str2 = str3;
                                                            str = str2;
                                                            bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                            cyb.A1(r27 == 0 ? F05 : F06, r10);
                                                            i26 = r27 + 1;
                                                            i25 = i34222;
                                                            z97VarArr = r33;
                                                        }
                                                        z97[] z97VarArr2222 = z97VarArr;
                                                        RectF rectF222 = new RectF();
                                                        if (aybVar != null) {
                                                        }
                                                        if (i22 != 0) {
                                                        }
                                                        if (!z2) {
                                                        }
                                                        paint.setColor(F0);
                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                        if (mutate != null) {
                                                        }
                                                        if (mutate2 != null) {
                                                        }
                                                        z97VarArr2222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                                        z97VarArr2222[1].p(0, 560, 522);
                                                        z97VarArr2222[1].draw(canvas);
                                                        z97VarArr2222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                                        z97VarArr2222[1].p(430, 560, 522);
                                                        z97VarArr2222[1].draw(canvas);
                                                        z97VarArr2222[0].setBounds(20, rv7.t5, 399, 415);
                                                        z97VarArr2222[0].p(rv7.t5, 560, 522);
                                                        z97VarArr2222[0].draw(canvas);
                                                        paint.setColor(i33222);
                                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                        if (mutate3 != null) {
                                                        }
                                                        if (mutate4 != null) {
                                                        }
                                                        r10 = 0;
                                                        r10 = 0;
                                                        str2 = null;
                                                        canvas.setBitmap(null);
                                                        File file2222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222));
                                                        goa.x();
                                                        str = file2222.getAbsolutePath();
                                                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                    }
                                                    i21 = i20;
                                                    i22 = i3;
                                                    i23 = i4;
                                                }
                                            }
                                            i18 = i17;
                                            strArr2 = strArr;
                                            i19 = F03;
                                            i20 = i12;
                                            i21 = i20;
                                            i22 = i3;
                                            i23 = i4;
                                        }
                                        int i322222 = i18;
                                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                        cyb.A1(F02, mutate);
                                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                        cyb.A1(F02, mutate2);
                                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                        cyb.A1(F04, mutate3);
                                        int i332222 = i19;
                                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                        cyb.A1(F04, mutate4);
                                        i25 = 2;
                                        z97VarArr = new z97[2];
                                        bybVar = bybVar2;
                                        i26 = 0;
                                        while (true) {
                                            int i342222 = i25;
                                            if (i26 >= i25) {
                                                break;
                                            }
                                            try {
                                                z97[] z97VarArr3 = z97VarArr;
                                                int i35 = i26;
                                                qxb qxbVar = new qxb(i26 == 1, R0, (byte) 0);
                                                z97VarArr3[i35] = qxbVar;
                                                cyb.A1(i35 == 0 ? F05 : F06, qxbVar);
                                                i26 = i35 + 1;
                                                i25 = i342222;
                                                z97VarArr = z97VarArr3;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            th = th5;
                                            r10 = 0;
                                            z = true;
                                            str3 = r10;
                                            bg4.g(th, z);
                                            str2 = str3;
                                            str = str2;
                                            bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                        }
                                        z97[] z97VarArr22222 = z97VarArr;
                                        RectF rectF2222 = new RectF();
                                        r10 = (aybVar != null || TextUtils.isEmpty(aybVar.o) || (d = l6d.d(aybVar.o)) == null) ? 0 : d.a;
                                        if (i22 != 0) {
                                            if (i21 == 0 && r10 == 0) {
                                                colorDrawable = new ColorDrawable(i22);
                                            } else {
                                                R0.get(cyb.Ce, -1);
                                                ?? xn7Var = new xn7(false, i22, i21, i23, i322222);
                                                colorDrawable = xn7Var;
                                                if (r10 != 0) {
                                                    xn7Var.v((int) (aybVar.p * 100.0f), r10);
                                                    xn7Var.w(xn7Var.f());
                                                    colorDrawable = xn7Var;
                                                }
                                            }
                                            colorDrawable.setBounds(0, rv7.E1, a.getWidth(), a.getHeight() - rv7.E1);
                                            colorDrawable.draw(canvas);
                                            i27 = 120;
                                            bitmap = a;
                                            z2 = true;
                                        } else {
                                            if (i >= 0 || !TextUtils.isEmpty(strArr2[0])) {
                                                try {
                                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    if (TextUtils.isEmpty(strArr2[0])) {
                                                        fileInputStream = new FileInputStream(str4);
                                                        try {
                                                            r10 = fileInputStream.getChannel();
                                                            i27 = 120;
                                                            bitmap = a;
                                                            try {
                                                                r10.position(i);
                                                                BitmapFactory.decodeStream(fileInputStream, null, options);
                                                                file = null;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                z = true;
                                                                try {
                                                                    try {
                                                                        bg4.g(th, true);
                                                                        if (fileInputStream != null) {
                                                                            try {
                                                                                fileInputStream.close();
                                                                            } catch (Exception e8) {
                                                                                bg4.g(e8, true);
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                str3 = null;
                                                                            }
                                                                        }
                                                                        z2 = false;
                                                                        if (!z2) {
                                                                        }
                                                                        paint.setColor(F0);
                                                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                                        if (mutate != null) {
                                                                        }
                                                                        if (mutate2 != null) {
                                                                        }
                                                                        z97VarArr22222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                                                        z97VarArr22222[1].p(0, 560, 522);
                                                                        z97VarArr22222[1].draw(canvas);
                                                                        z97VarArr22222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                                                        z97VarArr22222[1].p(430, 560, 522);
                                                                        z97VarArr22222[1].draw(canvas);
                                                                        z97VarArr22222[0].setBounds(20, rv7.t5, 399, 415);
                                                                        z97VarArr22222[0].p(rv7.t5, 560, 522);
                                                                        z97VarArr22222[0].draw(canvas);
                                                                        paint.setColor(i332222);
                                                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                                        if (mutate3 != null) {
                                                                        }
                                                                        if (mutate4 != null) {
                                                                        }
                                                                        r10 = 0;
                                                                        r10 = 0;
                                                                        str2 = null;
                                                                        canvas.setBitmap(null);
                                                                        File file22222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222));
                                                                        goa.x();
                                                                        str = file22222.getAbsolutePath();
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                }
                                                                bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            i27 = 120;
                                                            bitmap = a;
                                                            z = true;
                                                            bg4.g(th, true);
                                                            if (fileInputStream != null) {
                                                            }
                                                            z2 = false;
                                                            if (!z2) {
                                                            }
                                                            paint.setColor(F0);
                                                            canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                                            if (mutate != null) {
                                                            }
                                                            if (mutate2 != null) {
                                                            }
                                                            z97VarArr22222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                                            z97VarArr22222[1].p(0, 560, 522);
                                                            z97VarArr22222[1].draw(canvas);
                                                            z97VarArr22222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                                            z97VarArr22222[1].p(430, 560, 522);
                                                            z97VarArr22222[1].draw(canvas);
                                                            z97VarArr22222[0].setBounds(20, rv7.t5, 399, 415);
                                                            z97VarArr22222[0].p(rv7.t5, 560, 522);
                                                            z97VarArr22222[0].draw(canvas);
                                                            paint.setColor(i332222);
                                                            canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                                            if (mutate3 != null) {
                                                            }
                                                            if (mutate4 != null) {
                                                            }
                                                            r10 = 0;
                                                            r10 = 0;
                                                            str2 = null;
                                                            canvas.setBitmap(null);
                                                            File file222222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                                            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222));
                                                            goa.x();
                                                            str = file222222.getAbsolutePath();
                                                            bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                                        }
                                                    } else {
                                                        File d2 = d6d.d(strArr2[0]);
                                                        BitmapFactory.decodeFile(d2.getAbsolutePath(), options);
                                                        file = d2;
                                                        i27 = 120;
                                                        bitmap = a;
                                                        fileInputStream = null;
                                                    }
                                                    int i36 = options.outWidth;
                                                    if (i36 > 0 && (i28 = options.outHeight) > 0) {
                                                        float min = Math.min(i36 / 560.0f, i28 / 560.0f);
                                                        options.inSampleSize = 1;
                                                        if (min > 1.0f) {
                                                            do {
                                                                i29 = options.inSampleSize << 1;
                                                                options.inSampleSize = i29;
                                                            } while (i29 < min);
                                                        }
                                                        options.inJustDecodeBounds = false;
                                                        if (file != null) {
                                                            decodeStream = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                                                        } else {
                                                            fileInputStream.getChannel().position(i);
                                                            decodeStream = BitmapFactory.decodeStream(fileInputStream, null, options);
                                                        }
                                                        if (decodeStream != null) {
                                                            Paint paint2 = new Paint();
                                                            paint2.setFilterBitmap(true);
                                                            float min2 = Math.min(decodeStream.getWidth() / 560.0f, decodeStream.getHeight() / 560.0f);
                                                            rectF2222.set(0.0f, 0.0f, decodeStream.getWidth() / min2, decodeStream.getHeight() / min2);
                                                            rectF2222.offset((bitmap.getWidth() - rectF2222.width()) / 2.0f, (bitmap.getHeight() - rectF2222.height()) / 2.0f);
                                                            r10 = 0;
                                                            canvas.drawBitmap(decodeStream, (Rect) null, rectF2222, paint2);
                                                            z2 = true;
                                                            if (fileInputStream != null) {
                                                                try {
                                                                    fileInputStream.close();
                                                                } catch (Exception e9) {
                                                                    bg4.g(e9, true);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    z2 = false;
                                                    if (fileInputStream != null) {
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    i27 = 120;
                                                    bitmap = a;
                                                    fileInputStream = null;
                                                }
                                            } else {
                                                i27 = 120;
                                                bitmap = a;
                                            }
                                            z2 = false;
                                        }
                                        if (!z2) {
                                            xn7 O = cyb.O(bitmap.getWidth(), bitmap.getHeight() - 120);
                                            O.setBounds(0, i27, bitmap.getWidth(), bitmap.getHeight() - 120);
                                            O.draw(canvas);
                                        }
                                        paint.setColor(F0);
                                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                        if (mutate != null) {
                                            int intrinsicHeight = (120 - mutate.getIntrinsicHeight()) / 2;
                                            mutate.setBounds(13, intrinsicHeight, mutate.getIntrinsicWidth() + 13, mutate.getIntrinsicHeight() + intrinsicHeight);
                                            mutate.draw(canvas);
                                        }
                                        if (mutate2 != null) {
                                            int width = (bitmap.getWidth() - mutate2.getIntrinsicWidth()) - 10;
                                            int intrinsicHeight2 = (120 - mutate2.getIntrinsicHeight()) / 2;
                                            mutate2.setBounds(width, intrinsicHeight2, mutate2.getIntrinsicWidth() + width, mutate2.getIntrinsicHeight() + intrinsicHeight2);
                                            mutate2.draw(canvas);
                                        }
                                        z97VarArr22222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                        z97VarArr22222[1].p(0, 560, 522);
                                        z97VarArr22222[1].draw(canvas);
                                        z97VarArr22222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                        z97VarArr22222[1].p(430, 560, 522);
                                        z97VarArr22222[1].draw(canvas);
                                        z97VarArr22222[0].setBounds(20, rv7.t5, 399, 415);
                                        z97VarArr22222[0].p(rv7.t5, 560, 522);
                                        z97VarArr22222[0].draw(canvas);
                                        paint.setColor(i332222);
                                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                        if (mutate3 != null) {
                                            int height = (bitmap.getHeight() - 120) + ((120 - mutate3.getIntrinsicHeight()) / 2);
                                            mutate3.setBounds(22, height, mutate3.getIntrinsicWidth() + 22, mutate3.getIntrinsicHeight() + height);
                                            mutate3.draw(canvas);
                                        }
                                        if (mutate4 != null) {
                                            int width2 = (bitmap.getWidth() - mutate4.getIntrinsicWidth()) - 22;
                                            int height2 = (bitmap.getHeight() - 120) + ((120 - mutate4.getIntrinsicHeight()) / 2);
                                            mutate4.setBounds(width2, height2, mutate4.getIntrinsicWidth() + width2, mutate4.getIntrinsicHeight() + height2);
                                            mutate4.draw(canvas);
                                        }
                                        r10 = 0;
                                        r10 = 0;
                                        str2 = null;
                                        canvas.setBitmap(null);
                                        File file2222222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222));
                                        goa.x();
                                        str = file2222222.getAbsolutePath();
                                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                    }
                                }
                                if (i16 != 0) {
                                    i5 = i16;
                                }
                                i17 = i5;
                                if (TextUtils.isEmpty(strArr[i6])) {
                                }
                                int i3222222 = i18;
                                mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                                cyb.A1(F02, mutate);
                                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                                cyb.A1(F02, mutate2);
                                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                                cyb.A1(F04, mutate3);
                                int i3322222 = i19;
                                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                                cyb.A1(F04, mutate4);
                                i25 = 2;
                                z97VarArr = new z97[2];
                                bybVar = bybVar2;
                                i26 = 0;
                                while (true) {
                                    int i3422222 = i25;
                                    if (i26 >= i25) {
                                    }
                                    th = th5;
                                    r10 = 0;
                                    z = true;
                                    str3 = r10;
                                    bg4.g(th, z);
                                    str2 = str3;
                                    str = str2;
                                    bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                                    cyb.A1(i35 == 0 ? F05 : F06, qxbVar);
                                    i26 = i35 + 1;
                                    i25 = i3422222;
                                    z97VarArr = z97VarArr3;
                                }
                                z97[] z97VarArr222222 = z97VarArr;
                                RectF rectF22222 = new RectF();
                                if (aybVar != null) {
                                }
                                if (i22 != 0) {
                                }
                                if (!z2) {
                                }
                                paint.setColor(F0);
                                canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                                if (mutate != null) {
                                }
                                if (mutate2 != null) {
                                }
                                z97VarArr222222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                                z97VarArr222222[1].p(0, 560, 522);
                                z97VarArr222222[1].draw(canvas);
                                z97VarArr222222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                                z97VarArr222222[1].p(430, 560, 522);
                                z97VarArr222222[1].draw(canvas);
                                z97VarArr222222[0].setBounds(20, rv7.t5, 399, 415);
                                z97VarArr222222[0].p(rv7.t5, 560, 522);
                                z97VarArr222222[0].draw(canvas);
                                paint.setColor(i3322222);
                                canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                                if (mutate3 != null) {
                                }
                                if (mutate4 != null) {
                                }
                                r10 = 0;
                                r10 = 0;
                                str2 = null;
                                canvas.setBitmap(null);
                                File file22222222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222));
                                goa.x();
                                str = file22222222.getAbsolutePath();
                                bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                            }
                        }
                        if (i14 != 0) {
                            i4 = i14;
                        }
                        if (aybVar == null) {
                        }
                        if (i15 == 0) {
                        }
                        i16 = i15;
                        if (i16 != 0) {
                        }
                        i17 = i5;
                        if (TextUtils.isEmpty(strArr[i6])) {
                        }
                        int i32222222 = i18;
                        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                        cyb.A1(F02, mutate);
                        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                        cyb.A1(F02, mutate2);
                        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                        cyb.A1(F04, mutate3);
                        int i33222222 = i19;
                        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                        cyb.A1(F04, mutate4);
                        i25 = 2;
                        z97VarArr = new z97[2];
                        bybVar = bybVar2;
                        i26 = 0;
                        while (true) {
                            int i34222222 = i25;
                            if (i26 >= i25) {
                            }
                            th = th5;
                            r10 = 0;
                            z = true;
                            str3 = r10;
                            bg4.g(th, z);
                            str2 = str3;
                            str = str2;
                            bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                            cyb.A1(i35 == 0 ? F05 : F06, qxbVar);
                            i26 = i35 + 1;
                            i25 = i34222222;
                            z97VarArr = z97VarArr3;
                        }
                        z97[] z97VarArr2222222 = z97VarArr;
                        RectF rectF222222 = new RectF();
                        if (aybVar != null) {
                        }
                        if (i22 != 0) {
                        }
                        if (!z2) {
                        }
                        paint.setColor(F0);
                        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                        if (mutate != null) {
                        }
                        if (mutate2 != null) {
                        }
                        z97VarArr2222222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                        z97VarArr2222222[1].p(0, 560, 522);
                        z97VarArr2222222[1].draw(canvas);
                        z97VarArr2222222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                        z97VarArr2222222[1].p(430, 560, 522);
                        z97VarArr2222222[1].draw(canvas);
                        z97VarArr2222222[0].setBounds(20, rv7.t5, 399, 415);
                        z97VarArr2222222[0].p(rv7.t5, 560, 522);
                        z97VarArr2222222[0].draw(canvas);
                        paint.setColor(i33222222);
                        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                        if (mutate3 != null) {
                        }
                        if (mutate4 != null) {
                        }
                        r10 = 0;
                        r10 = 0;
                        str2 = null;
                        canvas.setBitmap(null);
                        File file222222222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file222222222));
                        goa.x();
                        str = file222222222.getAbsolutePath();
                        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                    }
                }
                i11 = i10 == 0 ? i10 : i2;
                if (aybVar != null) {
                }
                if (i13 == 0) {
                }
                i14 = i13;
                if (i14 != 0) {
                }
                if (aybVar == null) {
                }
                if (i15 == 0) {
                }
                i16 = i15;
                if (i16 != 0) {
                }
                i17 = i5;
                if (TextUtils.isEmpty(strArr[i6])) {
                }
                int i322222222 = i18;
                mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
                cyb.A1(F02, mutate);
                mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
                cyb.A1(F02, mutate2);
                mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
                cyb.A1(F04, mutate3);
                int i332222222 = i19;
                mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
                cyb.A1(F04, mutate4);
                i25 = 2;
                z97VarArr = new z97[2];
                bybVar = bybVar2;
                i26 = 0;
                while (true) {
                    int i342222222 = i25;
                    if (i26 >= i25) {
                    }
                    th = th5;
                    r10 = 0;
                    z = true;
                    str3 = r10;
                    bg4.g(th, z);
                    str2 = str3;
                    str = str2;
                    bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
                    cyb.A1(i35 == 0 ? F05 : F06, qxbVar);
                    i26 = i35 + 1;
                    i25 = i342222222;
                    z97VarArr = z97VarArr3;
                }
                z97[] z97VarArr22222222 = z97VarArr;
                RectF rectF2222222 = new RectF();
                if (aybVar != null) {
                }
                if (i22 != 0) {
                }
                if (!z2) {
                }
                paint.setColor(F0);
                canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
                if (mutate != null) {
                }
                if (mutate2 != null) {
                }
                z97VarArr22222222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
                z97VarArr22222222[1].p(0, 560, 522);
                z97VarArr22222222[1].draw(canvas);
                z97VarArr22222222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
                z97VarArr22222222[1].p(430, 560, 522);
                z97VarArr22222222[1].draw(canvas);
                z97VarArr22222222[0].setBounds(20, rv7.t5, 399, 415);
                z97VarArr22222222[0].p(rv7.t5, 560, 522);
                z97VarArr22222222[0].draw(canvas);
                paint.setColor(i332222222);
                canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
                if (mutate3 != null) {
                }
                if (mutate4 != null) {
                }
                r10 = 0;
                r10 = 0;
                str2 = null;
                canvas.setBitmap(null);
                File file2222222222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file2222222222));
                goa.x();
                str = file2222222222.getAbsolutePath();
                bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
            }
        }
        if (i8 != 0) {
            i3 = i8;
        }
        if (aybVar == null) {
        }
        if (i9 == 0) {
        }
        i10 = i9;
        if (i10 == 0) {
        }
        if (aybVar != null) {
        }
        if (i13 == 0) {
        }
        i14 = i13;
        if (i14 != 0) {
        }
        if (aybVar == null) {
        }
        if (i15 == 0) {
        }
        i16 = i15;
        if (i16 != 0) {
        }
        i17 = i5;
        if (TextUtils.isEmpty(strArr[i6])) {
        }
        int i3222222222 = i18;
        mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
        cyb.A1(F02, mutate);
        mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        cyb.A1(F02, mutate2);
        mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        cyb.A1(F04, mutate3);
        int i3322222222 = i19;
        mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        cyb.A1(F04, mutate4);
        i25 = 2;
        z97VarArr = new z97[2];
        bybVar = bybVar2;
        i26 = 0;
        while (true) {
            int i3422222222 = i25;
            if (i26 >= i25) {
            }
            th = th5;
            r10 = 0;
            z = true;
            str3 = r10;
            bg4.g(th, z);
            str2 = str3;
            str = str2;
            bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
            cyb.A1(i35 == 0 ? F05 : F06, qxbVar);
            i26 = i35 + 1;
            i25 = i3422222222;
            z97VarArr = z97VarArr3;
        }
        z97[] z97VarArr222222222 = z97VarArr;
        RectF rectF22222222 = new RectF();
        if (aybVar != null) {
        }
        if (i22 != 0) {
        }
        if (!z2) {
        }
        paint.setColor(F0);
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), 120.0f, paint);
        if (mutate != null) {
        }
        if (mutate2 != null) {
        }
        z97VarArr222222222[1].setBounds(rv7.q2, rv7.s3, bitmap.getWidth() - 20, rv7.e5);
        z97VarArr222222222[1].p(0, 560, 522);
        z97VarArr222222222[1].draw(canvas);
        z97VarArr222222222[1].setBounds(rv7.q2, 430, bitmap.getWidth() - 20, 522);
        z97VarArr222222222[1].p(430, 560, 522);
        z97VarArr222222222[1].draw(canvas);
        z97VarArr222222222[0].setBounds(20, rv7.t5, 399, 415);
        z97VarArr222222222[0].p(rv7.t5, 560, 522);
        z97VarArr222222222[0].draw(canvas);
        paint.setColor(i3322222222);
        canvas.drawRect(0.0f, bitmap.getHeight() - 120, bitmap.getWidth(), bitmap.getHeight(), paint);
        if (mutate3 != null) {
        }
        if (mutate4 != null) {
        }
        r10 = 0;
        r10 = 0;
        str2 = null;
        canvas.setBitmap(null);
        File file22222222222 = new File(wf4.A(4), "-2147483648_" + goa.p() + ".jpg");
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file22222222222));
        goa.x();
        str = file22222222222.getAbsolutePath();
        bm.f3(new l25((Object) lj7Var, (Object) str, (Object) str4, (Object) aybVar, (Object) bybVar, (byte) 21));
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x001b, code lost:
    
        if (r6.length < 16) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        SQLitePreparedStatement sQLitePreparedStatement;
        int length;
        SQLitePreparedStatement executeFast;
        zl7 zl7Var = (zl7) this.b;
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) this.e;
        boolean z = true;
        try {
            try {
                byte[] bArr = encryptedChat.key_hash;
                if (bArr != null) {
                    try {
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = null;
                        try {
                            zl7Var.p(e, z);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    }
                }
                byte[] bArr2 = encryptedChat.auth_key;
                if (bArr2 != null) {
                    Typeface typeface = bm.a;
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                    encryptedChat.key_hash = bArr3;
                }
                SQLitePreparedStatement executeFast2 = zl7Var.b.executeFast("REPLACE INTO enc_chats VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                try {
                    try {
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(encryptedChat.getObjectSize());
                        byte[] bArr4 = encryptedChat.a_or_b;
                        if (bArr4 != null) {
                            try {
                                length = bArr4.length;
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast2;
                                zl7Var.p(e, z);
                                if (sQLitePreparedStatement != null) {
                                }
                            }
                        } else {
                            length = 1;
                        }
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length);
                        byte[] bArr5 = encryptedChat.auth_key;
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(bArr5 != null ? bArr5.length : 1);
                        byte[] bArr6 = encryptedChat.future_auth_key;
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(bArr6 != null ? bArr6.length : 1);
                        byte[] bArr7 = encryptedChat.key_hash;
                        NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(bArr7 != null ? bArr7.length : 1);
                        encryptedChat.serializeToStream(nativeByteBuffer);
                        executeFast2.bindInteger(1, encryptedChat.id);
                        executeFast2.bindLong(2, user.id);
                        executeFast2.bindString(3, zl7.L(user));
                        executeFast2.bindByteBuffer(4, nativeByteBuffer);
                        byte[] bArr8 = encryptedChat.a_or_b;
                        if (bArr8 != null) {
                            nativeByteBuffer2.writeBytes(bArr8);
                        }
                        byte[] bArr9 = encryptedChat.auth_key;
                        if (bArr9 != null) {
                            nativeByteBuffer3.writeBytes(bArr9);
                        }
                        byte[] bArr10 = encryptedChat.future_auth_key;
                        if (bArr10 != null) {
                            nativeByteBuffer4.writeBytes(bArr10);
                        }
                        byte[] bArr11 = encryptedChat.key_hash;
                        if (bArr11 != null) {
                            nativeByteBuffer5.writeBytes(bArr11);
                        }
                        executeFast2.bindByteBuffer(5, nativeByteBuffer2);
                        executeFast2.bindByteBuffer(6, nativeByteBuffer3);
                        executeFast2.bindInteger(7, encryptedChat.ttl);
                        executeFast2.bindInteger(8, encryptedChat.layer);
                        executeFast2.bindInteger(9, encryptedChat.seq_in);
                        executeFast2.bindInteger(10, encryptedChat.seq_out);
                        executeFast2.bindInteger(11, (encryptedChat.key_use_count_in << 16) | encryptedChat.key_use_count_out);
                        executeFast2.bindLong(12, encryptedChat.exchange_id);
                        executeFast2.bindInteger(13, encryptedChat.key_create_date);
                        executeFast2.bindLong(14, encryptedChat.future_key_fingerprint);
                        executeFast2.bindByteBuffer(15, nativeByteBuffer4);
                        executeFast2.bindByteBuffer(16, nativeByteBuffer5);
                        executeFast2.bindInteger(17, encryptedChat.in_seq_no);
                        executeFast2.bindLong(18, encryptedChat.admin_id);
                        executeFast2.bindInteger(19, encryptedChat.mtproto_seq);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        nativeByteBuffer2.reuse();
                        nativeByteBuffer3.reuse();
                        nativeByteBuffer4.reuse();
                        nativeByteBuffer5.reuse();
                        executeFast = zl7Var.b.executeFast("REPLACE INTO dialogs VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = executeFast2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = executeFast2;
                }
            } catch (Exception e4) {
                e = e4;
                z = true;
            }
        } catch (Throwable th3) {
            th = th3;
            sQLitePreparedStatement = null;
        }
        try {
            executeFast.bindLong(1, tL_dialog.id);
            executeFast.bindInteger(2, tL_dialog.last_message_date);
            executeFast.bindInteger(3, tL_dialog.unread_count);
            executeFast.bindInteger(4, tL_dialog.top_message);
            executeFast.bindInteger(5, tL_dialog.read_inbox_max_id);
            executeFast.bindInteger(6, tL_dialog.read_outbox_max_id);
            executeFast.bindInteger(7, 0);
            executeFast.bindInteger(8, tL_dialog.unread_mentions_count);
            executeFast.bindInteger(9, tL_dialog.pts);
            executeFast.bindInteger(10, 0);
            executeFast.bindInteger(11, tL_dialog.pinnedNum);
            executeFast.bindInteger(12, tL_dialog.flags);
            executeFast.bindInteger(13, tL_dialog.folder_id);
            executeFast.bindNull(14);
            executeFast.bindInteger(15, tL_dialog.unread_reactions_count);
            executeFast.bindInteger(16, 0);
            executeFast.bindInteger(17, tL_dialog.ttl_period);
            executeFast.bindInteger(18, tL_dialog.unread_poll_votes_count);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e5) {
            e = e5;
            sQLitePreparedStatement = executeFast;
            z = true;
            zl7Var.p(e, z);
            if (sQLitePreparedStatement != null) {
            }
        } catch (Throwable th4) {
            th = th4;
            sQLitePreparedStatement = executeFast;
            if (sQLitePreparedStatement != null) {
            }
            throw th;
        }
    }

    private final void c() {
        ze8 ze8Var = (ze8) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
        xmc xmcVar = (xmc) this.e;
        ef8 ef8Var = ze8Var.x;
        if (tLObject instanceof TL_stories.TL_stories_stories) {
            TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject;
            lj7.s1(ef8Var.d2).k4(tL_stories_stories.users, false);
            lj7.s1(ef8Var.d2).d4(tL_stories_stories.chats, false);
            for (int i = 0; i < tL_stories_stories.stories.size(); i++) {
                if (tL_stories_stories.stories.get(i).id == storyItem.id) {
                    xmcVar.a(tL_stories_stories.stories.get(i).media.document);
                    return;
                }
            }
        }
        xmcVar.a(null);
    }

    private final void d() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        tu6 tu6Var = (tu6) this.c;
        String str = (String) this.d;
        Bitmap bitmap = (Bitmap) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (tu6Var.g != null) {
            try {
                new File(tu6Var.g).delete();
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
        tu6Var.d = -1L;
        tu6Var.g = str;
        tu6Var.e = null;
        tu6Var.f = null;
        photoViewer.p5.b.setLoading(false);
        xl8 xl8Var = photoViewer.d;
        if (xl8Var != null) {
            xl8Var.X(photoViewer.O4);
        }
        dk8 dk8Var = photoViewer.h1;
        if (dk8Var != null) {
            dk8Var.setImage(bitmap);
        }
        photoViewer.o2(0);
        CheckBox checkBox = photoViewer.O0;
        if (checkBox.y) {
            return;
        }
        checkBox.callOnClick();
    }

    private final void e() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        tu6 tu6Var = (tu6) this.c;
        tu6 tu6Var2 = (tu6) this.d;
        String str = (String) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        Bitmap decodeFile = BitmapFactory.decodeFile(tu6Var.I);
        if (decodeFile == null) {
            bm.f3(new oi8(photoViewer, (byte) 4));
            return;
        }
        int[] iArr = new int[11];
        AnimatedFileNative.d(tu6Var2.I, iArr, 0L);
        int max = Math.max(iArr[1], tu6Var2.F);
        int max2 = Math.max(iArr[2], tu6Var2.G);
        if ((iArr[8] / 90) % 2 == 1) {
            max2 = max;
            max = max2;
        }
        float f = max;
        float f2 = max2;
        float max3 = Math.max(decodeFile.getWidth() / f, decodeFile.getHeight() / f2);
        int i = (int) (f * max3);
        int i2 = (int) (f2 * max3);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        canvas.translate(createBitmap.getWidth() / 2, createBitmap.getHeight() / 2);
        float max4 = Math.max(createBitmap.getWidth() / decodeFile.getWidth(), createBitmap.getHeight() / decodeFile.getHeight());
        canvas.scale(max4, max4);
        canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2, (-decodeFile.getHeight()) / 2, paint);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.close();
            Bitmap createBitmap2 = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.translate(createBitmap2.getWidth() / 2.0f, createBitmap2.getHeight() / 2.0f);
            float max5 = Math.max(createBitmap2.getWidth() / createBitmap.getWidth(), createBitmap2.getHeight() / createBitmap.getHeight());
            canvas2.scale(max5, max5);
            canvas2.drawBitmap(createBitmap, (-createBitmap.getWidth()) / 2.0f, (-createBitmap.getHeight()) / 2.0f, paint);
            bm.f3(new x37(photoViewer, tu6Var2, str, createBitmap2, (byte) 21));
        } catch (Exception e) {
            bg4.g(e, true);
            bm.f3(new oi8(photoViewer, (byte) 5));
        }
    }

    private final void f() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ij8 ij8Var = (ij8) this.e;
        Drawable[] drawableArr = PhotoViewer.f9;
        ImageView imageView = photoViewer.x3;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
            photoViewer.x3.setVisibility(0);
            SurfaceView surfaceView = photoViewer.D2;
            if (surfaceView != null) {
                surfaceView.setVisibility(4);
            }
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            ij8Var.run();
        }
    }

    private final void g() {
        wj8 wj8Var = (wj8) this.b;
        TLObject tLObject = (TLObject) this.c;
        dlc dlcVar = (dlc) this.d;
        TLRPC.Photo photo = (TLRPC.Photo) this.e;
        PhotoViewer photoViewer = wj8Var.b;
        if (tLObject instanceof TLRPC.TL_photos_photo) {
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            int i = photoViewer.U;
            ArrayList arrayList = photoViewer.e7;
            lj7.s1(i).k4(tL_photos_photo.users, false);
            TLRPC.User X1 = lj7.s1(photoViewer.U).X1(Long.valueOf(dlcVar.n));
            if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                int indexOf = arrayList.indexOf(photo);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_photos_photo.photo);
                }
                if (X1 != null) {
                    X1.photo.photo_id = tL_photos_photo.photo.id;
                    dlcVar.v(X1);
                    dlcVar.u(true);
                }
            }
        }
    }

    private final void h() {
        jv8 jv8Var = (jv8) this.b;
        Bitmap[] bitmapArr = (Bitmap[]) this.c;
        dib dibVar = (dib) this.d;
        boolean[] zArr = (boolean[]) this.e;
        cn0 cn0Var = jv8Var.H;
        Bitmap bitmap = jv8Var.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            jv8Var.a.recycle();
        }
        Bitmap bitmap2 = bitmapArr[0];
        jv8Var.a = bitmap2;
        if (dibVar != null && !dibVar.c && dibVar.K && bitmap2 != null) {
            dibVar.k0 = bitmap2.getWidth();
            dibVar.l0 = jv8Var.a.getHeight();
            dibVar.z();
        }
        if (zArr[0] && dibVar != null && cn0Var != null && jv8Var.a != null) {
            cn0Var.e();
            cn0Var.f(dibVar.b(0.2f, jv8Var.a), false);
            dkb dkbVar = jv8Var.w;
            if (dkbVar != null) {
                dkbVar.run();
            }
        }
        jv8Var.r();
        jv8Var.invalidate();
    }

    private final void i() {
        ((PrivacyControlActivity) this.b).E0((TLRPC.TL_error) this.c, (TLObject) this.d, (boolean[]) this.e);
    }

    private final void j() {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        de deVar = (de) this.c;
        TLObject tLObject = (TLObject) this.d;
        TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.e;
        privacySettingsActivity.getClass();
        try {
            deVar.dismiss();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            privacySettingsActivity.R = true;
            privacySettingsActivity.getContactsController().I = setaccountttl.ttl.days;
            privacySettingsActivity.a.f();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x09e6  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x08c3  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        Bundle bundle;
        yu5 yu5Var;
        boolean z;
        boolean z2;
        sz6 sz6Var;
        CharSequence charSequence;
        char c;
        CharSequence charSequence2;
        int i;
        to6 to6Var;
        ArrayList arrayList;
        int i2;
        py6 py6Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z3;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z4;
        TLRPC.User user;
        TLRPC.Chat M0;
        String str;
        String M02;
        int i4;
        String str2;
        String a0;
        e41 I;
        qb8 qb8Var;
        qb8 qb8Var2;
        dib dibVar;
        File file;
        ArrayList arrayList2;
        TL_stories.StoryItem storyItem;
        int i5;
        mmb mmbVar;
        byte b = 5;
        long j = 0;
        int i6 = 0;
        switch (this.a) {
            case 0:
                d47 d47Var = (d47) this.b;
                mm9 mm9Var = (mm9) this.c;
                try {
                    mm9Var.m(d47Var.b((a37) this.d, (ts6) this.e));
                    return;
                } catch (RuntimeException e) {
                    mm9Var.l(e);
                    return;
                }
            case 1:
                Bitmap bitmap2 = null;
                j80 j80Var = (j80) this.b;
                AtomicInteger atomicInteger = (AtomicInteger) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                if (atomicInteger.incrementAndGet() == arrayList3.size()) {
                    ArrayList arrayList5 = new ArrayList();
                    int i7 = 0;
                    while (i7 < arrayList4.size()) {
                        ne6 ne6Var = (ne6) arrayList4.get(i7);
                        if (ne6Var != null) {
                            try {
                                bitmap = (Bitmap) nye.a(ne6Var);
                            } catch (CancellationException | ExecutionException e2) {
                                synchronized (jqd.a) {
                                    Log.d("MediaSessionLegacyStub", jqd.a("Failed to get bitmap", e2));
                                }
                            }
                            kz6 kz6Var = (kz6) arrayList3.get(i7);
                            int i8 = c96.a;
                            String str3 = !kz6Var.a.equals("") ? bitmap2 : kz6Var.a;
                            sz6 sz6Var2 = kz6Var.d;
                            Bitmap bitmap3 = bitmap == null ? bitmap : bitmap2;
                            bundle = sz6Var2.K;
                            CharSequence charSequence3 = sz6Var2.a;
                            CharSequence charSequence4 = sz6Var2.g;
                            CharSequence charSequence5 = sz6Var2.f;
                            yu5Var = sz6Var2.L;
                            Integer num = sz6Var2.J;
                            Integer num2 = sz6Var2.q;
                            if (bundle != null) {
                                bundle = new Bundle(bundle);
                            }
                            z = num2 == null && num2.intValue() != -1;
                            z2 = num == null;
                            if (!z || z2) {
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                if (z) {
                                    sz6Var = sz6Var2;
                                } else {
                                    num2.getClass();
                                    sz6Var = sz6Var2;
                                    bundle.putLong("android.media.extra.BT_FOLDER_TYPE", c96.a(num2.intValue()));
                                }
                                if (z2) {
                                    num.getClass();
                                    bundle.putLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT", num.intValue());
                                }
                            } else {
                                sz6Var = sz6Var2;
                            }
                            if (!yu5Var.isEmpty()) {
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                bundle.putStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST", new ArrayList<>(yu5Var));
                            }
                            sz6 sz6Var3 = sz6Var;
                            charSequence = sz6Var3.e;
                            if (charSequence == null) {
                                if (bundle == null) {
                                    bundle = new Bundle();
                                }
                                bundle.putCharSequence("androidx.media3.mediadescriptioncompat.title", charSequence3);
                            } else {
                                CharSequence[] charSequenceArr = new CharSequence[3];
                                int i9 = 0;
                                int i10 = 0;
                                for (int i11 = 3; i9 < i11; i11 = 3) {
                                    String[] strArr = uz6.d;
                                    if (i10 < strArr.length) {
                                        int i12 = i10 + 1;
                                        String str4 = strArr[i10];
                                        str4.getClass();
                                        switch (str4.hashCode()) {
                                            case -1853648227:
                                                if (str4.equals("android.media.metadata.ARTIST")) {
                                                    c = 0;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case -1850878751:
                                                if (str4.equals("android.media.metadata.AUTHOR")) {
                                                    c = 1;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case -1224124471:
                                                if (str4.equals("android.media.metadata.WRITER")) {
                                                    c = 2;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 194702059:
                                                if (str4.equals("android.media.metadata.DISPLAY_SUBTITLE")) {
                                                    c = 3;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1058837545:
                                                if (str4.equals("android.media.metadata.DISPLAY_DESCRIPTION")) {
                                                    c = 4;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1684534006:
                                                if (str4.equals("android.media.metadata.COMPOSER")) {
                                                    c = 5;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1879671865:
                                                if (str4.equals("android.media.metadata.ALBUM")) {
                                                    c = 6;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1897146402:
                                                if (str4.equals("android.media.metadata.TITLE")) {
                                                    c = 7;
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            case 1965214221:
                                                if (str4.equals("android.media.metadata.ALBUM_ARTIST")) {
                                                    c = '\b';
                                                    break;
                                                }
                                                c = 65535;
                                                break;
                                            default:
                                                c = 65535;
                                                break;
                                        }
                                        switch (c) {
                                            case 0:
                                                charSequence2 = sz6Var3.b;
                                                break;
                                            case 1:
                                            default:
                                                charSequence2 = null;
                                                break;
                                            case 2:
                                                charSequence2 = sz6Var3.A;
                                                break;
                                            case 3:
                                                charSequence2 = charSequence5;
                                                break;
                                            case 4:
                                                charSequence2 = charSequence4;
                                                break;
                                            case 5:
                                                charSequence2 = sz6Var3.B;
                                                break;
                                            case 6:
                                                charSequence2 = sz6Var3.c;
                                                break;
                                            case 7:
                                                charSequence2 = charSequence3;
                                                break;
                                            case '\b':
                                                charSequence2 = sz6Var3.d;
                                                break;
                                        }
                                        if (!TextUtils.isEmpty(charSequence2)) {
                                            charSequenceArr[i9] = charSequence2;
                                            i9++;
                                        }
                                        i10 = i12;
                                    } else {
                                        charSequence = charSequenceArr[0];
                                        charSequence5 = charSequenceArr[1];
                                        charSequence4 = charSequenceArr[2];
                                    }
                                }
                                charSequence = charSequenceArr[0];
                                charSequence5 = charSequenceArr[1];
                                charSequence4 = charSequenceArr[2];
                            }
                            arrayList5.add(new s37(new sy6(str3, charSequence, charSequence5, charSequence4, bitmap3, sz6Var3.n, bundle, kz6Var.f.a), i7 != -1 ? -1L : i7));
                            i7++;
                            bitmap2 = null;
                        }
                        bitmap = bitmap2;
                        kz6 kz6Var2 = (kz6) arrayList3.get(i7);
                        int i82 = c96.a;
                        if (!kz6Var2.a.equals("")) {
                        }
                        sz6 sz6Var22 = kz6Var2.d;
                        if (bitmap == null) {
                        }
                        bundle = sz6Var22.K;
                        CharSequence charSequence32 = sz6Var22.a;
                        CharSequence charSequence42 = sz6Var22.g;
                        CharSequence charSequence52 = sz6Var22.f;
                        yu5Var = sz6Var22.L;
                        Integer num3 = sz6Var22.J;
                        Integer num22 = sz6Var22.q;
                        if (bundle != null) {
                        }
                        if (num22 == null) {
                        }
                        if (num3 == null) {
                        }
                        if (z) {
                        }
                        if (bundle == null) {
                        }
                        if (z) {
                        }
                        if (z2) {
                        }
                        if (!yu5Var.isEmpty()) {
                        }
                        sz6 sz6Var32 = sz6Var;
                        charSequence = sz6Var32.e;
                        if (charSequence == null) {
                        }
                        arrayList5.add(new s37(new sy6(str3, charSequence, charSequence52, charSequence42, bitmap3, sz6Var32.n, bundle, kz6Var2.f.a), i7 != -1 ? -1L : i7));
                        i7++;
                        bitmap2 = null;
                    }
                    ((u47) j80Var.e).p.U(arrayList5);
                    return;
                }
                return;
            case 2:
                d47 d47Var2 = (d47) this.b;
                r57 r57Var = (r57) this.c;
                a37 a37Var = (a37) this.d;
                List list = (List) this.e;
                if (d47Var2.i()) {
                    return;
                }
                d47Var2.t();
                r57Var.b(d47Var2.t, a37Var, list);
                return;
            case 3:
                w57 w57Var = (w57) this.c;
                d47 d47Var3 = (d47) this.b;
                a37 a37Var2 = (a37) this.d;
                pq5 pq5Var = (pq5) this.e;
                if (d47Var3.i()) {
                    w57Var.c.remove(a37Var2);
                    y9f.a(pq5Var);
                    return;
                }
                ne6 l = d47Var3.l(a37Var2);
                o9d o9dVar = new o9d();
                o9dVar.d = w57Var;
                o9dVar.a = a37Var2;
                o9dVar.b = d47Var3;
                o9dVar.c = pq5Var;
                l.b(new vw4((Object) l, (Object) o9dVar, (byte) 0), new wg2(w57Var, b));
                return;
            case 4:
                d47 d47Var4 = (d47) this.b;
                mka mkaVar = (mka) this.c;
                ew2 ew2Var = (ew2) this.d;
                ne6 ne6Var2 = (ne6) this.e;
                if (d47Var4.i()) {
                    mkaVar.l(null);
                    return;
                }
                try {
                    ew2Var.accept(ne6Var2);
                    mkaVar.l(null);
                    return;
                } catch (Throwable th) {
                    mkaVar.m(th);
                    return;
                }
            case 5:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                o61 o61Var = (o61) this.c;
                c81 c81Var = (c81) this.d;
                Runnable runnable = (Runnable) this.e;
                if (tL_error != null) {
                    m41.Y().g0(tL_error, false);
                    return;
                }
                o61Var.setLoading(false);
                c81Var.dismiss();
                zu2.u(null, 2131746687, m41.Y(), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 6:
                id7 id7Var = (id7) this.b;
                am1 am1Var = (am1) this.c;
                String str5 = (String) this.d;
                rbb rbbVar = (rbb) this.e;
                ld7 ld7Var = id7Var.w.d;
                if (am1Var != null) {
                    ld7Var.w.o(str5, am1Var);
                    if (!rbbVar.b && (i = rbbVar.a) >= 0) {
                        View m = ld7Var.h.m(i);
                        if (m instanceof cbb) {
                            id7Var.r.e = am1Var;
                            cbb cbbVar = (cbb) m;
                            cbbVar.b.u0.d(false, false);
                            cbbVar.g(false);
                        }
                    }
                }
                id7Var.f();
                return;
            case 7:
                lj7 lj7Var = (lj7) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.d;
                to6 to6Var2 = (to6) this.e;
                if (!arrayList6.isEmpty()) {
                    bm.f3(new tn6((Object) lj7Var, (Object) arrayList6, (Object) updates_difference, (byte) 28));
                }
                lj7Var.getMessagesStorage().n1(updates_difference.new_messages, true, false, false, lj7Var.getDownloadController().l(), false, 0, 0L);
                for (int i13 = 0; i13 < to6Var2.m(); i13++) {
                    long j2 = to6Var2.j(i13);
                    ArrayList arrayList7 = (ArrayList) to6Var2.n(i13);
                    lj7Var.getMediaDataController().Z0(arrayList7, j2, 0, 0L, new ee7(lj7Var, j2, arrayList7, (byte) 4), 0, null);
                }
                return;
            case 8:
                lj7 lj7Var2 = (lj7) this.b;
                TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) this.c;
                to6 to6Var3 = (to6) this.d;
                to6 to6Var4 = (to6) this.e;
                SparseBooleanArray sparseBooleanArray = lj7Var2.X1;
                SparseBooleanArray sparseBooleanArray2 = lj7Var2.W1;
                to6 to6Var5 = lj7Var2.V;
                SparseArray sparseArray = lj7Var2.X;
                to6 to6Var6 = lj7Var2.U;
                to6 to6Var7 = lj7Var2.T;
                ArrayList arrayList8 = lj7Var2.y;
                lj7Var2.g2 = false;
                lj7Var2.n(messages_dialogs.dialogs);
                py6 mediaDataController = lj7Var2.getMediaDataController();
                mediaDataController.G(false);
                mediaDataController.M0();
                lj7Var2.k4(messages_dialogs.users, false);
                lj7Var2.d4(messages_dialogs.chats, false);
                int i14 = 0;
                while (i14 < arrayList8.size()) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList8.get(i14);
                    if (!si3.B(dialog.id)) {
                        to6Var7.l(dialog.id);
                        ArrayList arrayList9 = (ArrayList) to6Var6.f(dialog.id);
                        to6Var6.l(dialog.id);
                        if (arrayList9 != null) {
                            int i15 = 0;
                            while (i15 < arrayList9.size()) {
                                ArrayList arrayList10 = arrayList9;
                                ab7 ab7Var = (ab7) arrayList10.get(i15);
                                if (ab7Var != null) {
                                    i2 = i15;
                                    py6Var = mediaDataController;
                                    if (ab7Var.k.peer_id.channel_id == 0) {
                                        sparseArray.remove(ab7Var.f1());
                                    }
                                    long j3 = ab7Var.k.random_id;
                                    if (j3 != 0) {
                                        to6Var5.l(j3);
                                    }
                                } else {
                                    i2 = i15;
                                    py6Var = mediaDataController;
                                }
                                i15 = i2 + 1;
                                arrayList9 = arrayList10;
                                mediaDataController = py6Var;
                            }
                        }
                    }
                    i14++;
                    mediaDataController = mediaDataController;
                }
                py6 py6Var2 = mediaDataController;
                int i16 = 0;
                while (i16 < to6Var3.m()) {
                    long j4 = to6Var3.j(i16);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) to6Var3.n(i16);
                    int i17 = i16;
                    py6Var2.C1(dialog2.id, 0L, dialog2.draft);
                    TLRPC.DraftMessage draftMessage = dialog2.draft;
                    if (draftMessage instanceof TLRPC.TL_draftMessage) {
                        py6Var2.V1(dialog2.id, 0L, draftMessage, null, false);
                    }
                    to6Var7.k(j4, dialog2);
                    ArrayList arrayList11 = (ArrayList) to6Var4.f(dialog2.id);
                    to6Var6.k(j4, arrayList11);
                    if (arrayList11 != null) {
                        int i18 = 0;
                        while (i18 < arrayList11.size()) {
                            ab7 ab7Var2 = (ab7) arrayList11.get(i18);
                            if (ab7Var2 != null) {
                                to6Var = to6Var4;
                                arrayList = arrayList11;
                                if (ab7Var2.k.peer_id.channel_id == 0) {
                                    sparseArray.put(ab7Var2.f1(), ab7Var2);
                                    lj7Var2.O = Math.min(lj7Var2.O, ab7Var2.k.date);
                                    long j5 = ab7Var2.k.random_id;
                                    if (j5 != 0) {
                                        to6Var5.k(j5, ab7Var2);
                                    }
                                }
                            } else {
                                to6Var = to6Var4;
                                arrayList = arrayList11;
                            }
                            i18++;
                            to6Var4 = to6Var;
                            arrayList11 = arrayList;
                        }
                    }
                    lj7Var2.l4.d(j4);
                    i16 = i17 + 1;
                    to6Var4 = to6Var4;
                }
                arrayList8.clear();
                int m2 = to6Var7.m();
                for (int i19 = 0; i19 < m2; i19++) {
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) to6Var7.n(i19);
                    if (lj7Var2.w0.h(dialog3.id) < 0) {
                        arrayList8.add(dialog3);
                    }
                }
                lj7Var2.i5(null);
                sparseBooleanArray2.put(0, true);
                sparseBooleanArray.put(0, false);
                sparseBooleanArray2.put(1, true);
                sparseBooleanArray.put(1, false);
                int m3 = lj7Var2.getUserConfig().m(0);
                long[] g = lj7Var2.getUserConfig().g(0);
                if (m3 < 400) {
                    long j6 = g[0];
                    if (j6 != -1 && j6 != 2147483647L) {
                        lj7Var2.d3(0, 0, 100, false, null);
                    }
                }
                lj7Var2.getNotificationCenter().k(3, new Object[0]);
                return;
            case 9:
                a();
                return;
            case 10:
                zl7 zl7Var = (zl7) this.b;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
                SparseIntArray sparseIntArray = (SparseIntArray) this.e;
                zl7Var.getClass();
                try {
                    if (zl7.t0(longSparseIntArray)) {
                        i3 = 0;
                    } else {
                        SQLitePreparedStatement executeFast = zl7Var.b.executeFast("DELETE FROM unread_push_messages WHERE uid = ? AND mid <= ?");
                        int i20 = 0;
                        while (i20 < longSparseIntArray.size()) {
                            try {
                                long keyAt = longSparseIntArray.keyAt(i20);
                                int i21 = longSparseIntArray.get(keyAt);
                                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                                Locale locale = Locale.US;
                                String str6 = "UPDATE messages_v2" + zl7Var.T + " SET read_state = read_state | 1 WHERE uid = %d AND mid > 0 AND mid <= %d AND read_state IN(0,2) AND out = 0";
                                Long valueOf = Long.valueOf(keyAt);
                                Integer valueOf2 = Integer.valueOf(i21);
                                int i22 = i6;
                                Object[] objArr = new Object[2];
                                objArr[i22] = valueOf;
                                objArr[1] = valueOf2;
                                sQLiteDatabase.executeFast(String.format(locale, str6, objArr)).stepThis().dispose();
                                executeFast.requery();
                                executeFast.bindLong(1, keyAt);
                                executeFast.bindInteger(2, i21);
                                executeFast.step();
                                i20++;
                                i6 = i22;
                            } catch (Exception e3) {
                                e = e3;
                                sQLitePreparedStatement = executeFast;
                                z3 = true;
                                try {
                                    zl7Var.p(e, z3);
                                    if (sQLitePreparedStatement == null) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLitePreparedStatement = executeFast;
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        i3 = i6;
                        executeFast.dispose();
                    }
                    if (!zl7.t0(longSparseIntArray2)) {
                        for (int i23 = i3; i23 < longSparseIntArray2.size(); i23++) {
                            long keyAt2 = longSparseIntArray2.keyAt(i23);
                            int i24 = longSparseIntArray2.get(keyAt2);
                            SQLiteDatabase sQLiteDatabase2 = zl7Var.b;
                            Locale locale2 = Locale.US;
                            sQLiteDatabase2.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = " + keyAt2 + " AND mid > 0 AND mid <= " + i24 + " AND read_state IN(0,2) AND out = 1").stepThis().dispose();
                        }
                    }
                    if (sparseIntArray != null) {
                        if ((sparseIntArray.size() == 0 ? 1 : i3) == 0) {
                            for (int i25 = i3; i25 < sparseIntArray.size(); i25++) {
                                long E = si3.E(sparseIntArray.keyAt(i25));
                                int valueAt = sparseIntArray.valueAt(i25);
                                SQLitePreparedStatement executeFast2 = zl7Var.b.executeFast("UPDATE messages_v2 SET read_state = read_state | 1 WHERE uid = ? AND date <= ? AND read_state IN(0,2) AND out = 1");
                                try {
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, E);
                                    executeFast2.bindInteger(2, valueAt);
                                    executeFast2.step();
                                    executeFast2.dispose();
                                } catch (Exception e4) {
                                    e = e4;
                                    sQLitePreparedStatement = executeFast2;
                                    z3 = true;
                                    zl7Var.p(e, z3);
                                    if (sQLitePreparedStatement == null) {
                                        sQLitePreparedStatement.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast2;
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    e = e5;
                    z3 = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
            case 11:
                b();
                return;
            case 12:
                zl7 zl7Var2 = (zl7) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                String str7 = (String) this.d;
                String str8 = (String) this.e;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase3 = zl7Var2.b;
                        try {
                            if (document != null) {
                                sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET document = ? WHERE image_url = ?");
                                sQLitePreparedStatement2.requery();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(document.getObjectSize());
                                document.serializeToStream(nativeByteBuffer);
                                sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer);
                                sQLitePreparedStatement2.bindString(2, str7);
                                sQLitePreparedStatement2.step();
                                sQLitePreparedStatement2.dispose();
                                nativeByteBuffer.reuse();
                            } else {
                                sQLitePreparedStatement2 = sQLiteDatabase3.executeFast("UPDATE web_recent_v3 SET local_url = ? WHERE image_url = ?");
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindString(1, str8);
                                sQLitePreparedStatement2.bindString(2, str7);
                                sQLitePreparedStatement2.step();
                                sQLitePreparedStatement2.dispose();
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z4 = true;
                            zl7Var2.p(e, z4);
                            if (sQLitePreparedStatement2 == null) {
                                return;
                            }
                            sQLitePreparedStatement2.dispose();
                            return;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                    z4 = true;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    throw th;
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 13:
                ((NativeInstance) this.b).lambda$onAudioLevelsUpdated$1((int[]) this.c, (float[]) this.d, (boolean[]) this.e);
                return;
            case 14:
                bu7 bu7Var = (bu7) this.b;
                hu1 hu1Var = (hu1) this.c;
                TLObject tLObject = (TLObject) this.d;
                sa5 sa5Var = (sa5) this.e;
                hu1Var.c(false);
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    bu7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bu7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user = bu7Var.a().X1(Long.valueOf(n));
                        sa5Var.a(user);
                        return;
                    }
                }
                user = null;
                sa5Var.a(user);
                return;
            case 15:
                zx7 zx7Var = (zx7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.e;
                p4a p4aVar = zx7Var.h;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = zx7Var.n;
                if (notificationsCustomSettingsActivity.f) {
                    zx7Var.f = null;
                    zx7Var.d = arrayList12;
                    zx7Var.e = arrayList13;
                    p4aVar.f(arrayList14, null);
                    if (notificationsCustomSettingsActivity.f && !p4aVar.e()) {
                        notificationsCustomSettingsActivity.c.c();
                    }
                    zx7Var.f();
                    return;
                }
                return;
            case 16:
                OpusDred.lambda$whenReadyForGroupCall$0((boolean[]) this.b, (Runnable[]) this.c, (Runnable[]) this.d, (Runnable) this.e);
                return;
            case 17:
                p pVar = (p) this.b;
                fr5 fr5Var = (fr5) this.c;
                Activity activity = (Activity) this.d;
                TLRPC.Message message = (TLRPC.Message) this.e;
                String str9 = "";
                pVar.b1 = true;
                pVar.g1 = 1;
                pVar.C0(fr5Var, activity);
                TLRPC.InputInvoice inputInvoice = pVar.c1;
                boolean z5 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z6 = z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z7 = z5 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z5 && (qb8Var2 = pVar.a1) != null) {
                    qb8Var2.c(pVar.g1);
                }
                pVar.j0();
                if (z5 && (qb8Var = pVar.a1) != null) {
                    qb8Var.c(pVar.g1);
                }
                long g0 = pVar.g0();
                if (g0 > 0) {
                    str9 = rlc.l(pVar.getMessagesController().X1(Long.valueOf(g0)));
                } else if (g0 < 0 && (M0 = pVar.getMessagesController().M0(Long.valueOf(-g0))) != null) {
                    str9 = M0.title;
                }
                long f0 = pVar.f0();
                int i26 = z5 ? (z6 || z7) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z5) {
                    if (z7) {
                        i4 = 2131744652;
                        str = null;
                    } else {
                        str = null;
                        if (z6) {
                            i4 = 2131744660;
                        } else {
                            M02 = hi6.M0(2131744719, null);
                        }
                    }
                    M02 = hi6.M0(i4, str);
                } else {
                    M02 = null;
                }
                if (z5) {
                    a0 = z7 ? hi6.H(',', "StarsGiveawaySentPopupInfo", (int) f0) : hi6.K(z6 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) f0, ',', str9);
                    str2 = null;
                } else {
                    str2 = null;
                    a0 = hi6.a0(null, null, 2131747043, pVar.S0[0], pVar.r0);
                }
                SpannableStringBuilder V2 = bm.V2(a0);
                e S = LaunchActivity.S();
                if (S != null) {
                    m41 b0 = m41.b0(S);
                    if (g0 == 0 || M02 == null || z7) {
                        String str10 = M02;
                        I = str10 != null ? b0.I(i26, str10, V2) : b0.Q(i26, 36, V2);
                    } else {
                        I = b0.L(i26, M02, V2, hi6.M0(2131743107, str2), new x57((byte) 1, g0));
                    }
                    I.s = false;
                    I.j = 5000;
                    if (message != null) {
                        z93 z93Var = new z93(pVar, I, z6, message, (byte) 3);
                        i31 i31Var = I.e;
                        if (i31Var != null) {
                            i31Var.setOnClickListener(z93Var);
                        }
                    }
                    I.k(z7);
                    return;
                }
                return;
            case 18:
                ((p) this.b).m0((TLObject) this.c, (TLRPC.TL_error) this.d, (TL_account.getTmpPassword) this.e);
                return;
            case 19:
                ze8 ze8Var = (ze8) this.b;
                Activity activity2 = (Activity) this.c;
                nmb nmbVar = (nmb) this.d;
                cf8 cf8Var = (cf8) this.e;
                ulb D = ulb.D(activity2, ze8Var.x.d2);
                k40 k40Var = ze8Var.x.n2;
                if (k40Var != null && (mmbVar = (mmb) k40Var.c) != null) {
                    j = mmbVar.currentPosition;
                }
                zt3 zt3Var = lj7.s1(ze8Var.x.d2).O1().w;
                TL_stories.StoryItem storyItem2 = ze8Var.x.p1.a;
                long j7 = storyItem2.dialogId;
                ArrayList arrayList15 = zt3Var.b;
                int size = arrayList15.size();
                while (i6 < size) {
                    Object obj = arrayList15.get(i6);
                    int i27 = i6 + 1;
                    dib dibVar2 = (dib) obj;
                    if (dibVar2.g && storyItem2.id == dibVar2.f && j7 == dibVar2.e) {
                        TLRPC.MessageMedia messageMedia = storyItem2.media;
                        TLRPC.Document document2 = messageMedia.document;
                        if (document2 != null) {
                            i5 = i27;
                            long j8 = document2.id;
                            arrayList2 = arrayList15;
                            storyItem = storyItem2;
                            if (j8 != dibVar2.H) {
                                continue;
                            }
                        } else {
                            arrayList2 = arrayList15;
                            storyItem = storyItem2;
                            i5 = i27;
                        }
                        TLRPC.Photo photo = messageMedia.photo;
                        if (photo == null || photo.id == dibVar2.I) {
                            dibVar2.h = true;
                            dibVar = dibVar2;
                            if (dibVar != null || dibVar.u || (file = dibVar.L) == null || !file.exists()) {
                                dibVar = dib.n(ze8Var.x.p1.f(), ze8Var.x.p1.a);
                                dibVar.e = ze8Var.x.c1;
                            }
                            dib g2 = dibVar.g();
                            if (ze8Var.x.u0()) {
                                ef8 ef8Var = ze8Var.x;
                                g2.J0 = ef8Var.c1;
                                g2.L0 = lj7.o5(ef8Var.p1.a.media);
                                ufb ufbVar = nmbVar.O0;
                                if (ufbVar instanceof ofb) {
                                    g2.K0 = ((ofb) ufbVar).E;
                                }
                            }
                            D.S(plb.d(nmbVar), g2, j);
                            D.R = new qe8(ze8Var, (byte) 2);
                            D.S = new re8(ze8Var, cf8Var, (byte) 1);
                            return;
                        }
                    } else {
                        arrayList2 = arrayList15;
                        storyItem = storyItem2;
                        i5 = i27;
                    }
                    i6 = i5;
                    storyItem2 = storyItem;
                    arrayList15 = arrayList2;
                }
                dibVar = null;
                if (dibVar != null) {
                }
                dibVar = dib.n(ze8Var.x.p1.f(), ze8Var.x.p1.a);
                dibVar.e = ze8Var.x.c1;
                dib g22 = dibVar.g();
                if (ze8Var.x.u0()) {
                }
                D.S(plb.d(nmbVar), g22, j);
                D.R = new qe8(ze8Var, (byte) 2);
                D.S = new re8(ze8Var, cf8Var, (byte) 1);
                return;
            case 20:
                c();
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                ((cs8) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_stars.updatePaidMessagesPrice) this.e);
                return;
            case 26:
                h();
                return;
            case 27:
                i();
                return;
            case 28:
                j();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str11 = (String) this.e;
                RectF rectF = ProfileActivity.s7;
                profileActivity.M2(tL_error2, tLObject2, str11);
                return;
        }
    }

    public /* synthetic */ x37(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
