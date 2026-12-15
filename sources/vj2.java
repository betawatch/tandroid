// default package

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.ImageView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class vj2 implements hja, il0, ql7, pr2, SuccessContinuation, uf9, wn5, y59 {
    public static volatile vj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final ule f = new ule();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public vj2(byte b) {
        this.a = b;
        byte b2 = 12;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 10:
                this.b = new yv9((byte) 12);
                this.c = new SparseIntArray();
                break;
            case 20:
                this.b = new HashSet();
                break;
            case 26:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                we1 c = we1.c(a.b);
                p32 p32Var = new p32(b2);
                c.getClass();
                j7f.e("Must be called from the main thread.");
                gja gjaVar = c.c;
                gjaVar.getClass();
                try {
                    hqd hqdVar = gjaVar.a;
                    kld kldVar = new kld(p32Var);
                    Parcel R = hqdVar.R();
                    awd.d(R, kldVar);
                    hqdVar.V(R, 4);
                } catch (RemoteException e2) {
                    gja.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", hqd.class.getSimpleName());
                }
                this.b = new v37((byte) 23);
                gja b3 = c.b();
                this.c = b3;
                b3.a(this);
                Q(b3.c());
                break;
        }
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(m93.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, int i2, CharSequence charSequence) {
        char charAt;
        char charAt2 = charSequence.charAt(i2);
        int F = ct8.F(i);
        if (F != 0) {
            if (F == 1) {
                return charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ".indexOf(charAt2) >= 0;
            }
            if (F == 2) {
                if (charAt2 != 241) {
                    int i3 = i2 + 1;
                    return i3 < charSequence.length() && charAt2 >= '0' && charAt2 <= '9' && (charAt = charSequence.charAt(i3)) >= '0' && charAt <= '9';
                }
            }
        }
        if (charAt2 == 241 || charAt2 == 242 || charAt2 == 243 || charAt2 == 244 || " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ".indexOf(charAt2) >= 0) {
        }
    }

    public static boolean i(Editable editable, KeyEvent keyEvent, boolean z) {
        cic[] cicVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (cicVarArr = (cic[]) editable.getSpans(selectionStart, selectionEnd, cic.class)) != null && cicVarArr.length > 0) {
                for (cic cicVar : cicVarArr) {
                    int spanStart = editable.getSpanStart(cicVar);
                    int spanEnd = editable.getSpanEnd(cicVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public static vj2 s() {
        vj2 vj2Var;
        vj2 vj2Var2 = d;
        if (vj2Var2 != null) {
            return vj2Var2;
        }
        synchronized (vj2.class) {
            vj2Var = d;
            if (vj2Var == null) {
                vj2Var = new vj2((byte) 0);
                d = vj2Var;
            }
        }
        return vj2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0075, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:
    
        if (r11 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0094, code lost:
    
        if (r10 != (-1)) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean t(m04 m04Var, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    }
                                } else if (!z2) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                cic[] cicVarArr = (cic[]) editable.getSpans(selectionStart, min, cic.class);
                if (cicVarArr != null && cicVarArr.length > 0) {
                    for (cic cicVar : cicVarArr) {
                        int spanStart = editable.getSpanStart(cicVar);
                        int spanEnd = editable.getSpanEnd(cicVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    m04Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    m04Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final void A(i9 i9Var) {
        o9d o9dVar = (o9d) this.b;
        ((ActionMode.Callback) o9dVar.a).onDestroyActionMode(o9dVar.h(i9Var));
        bq bqVar = (bq) this.c;
        if (bqVar.F != null) {
            bqVar.f.getDecorView().removeCallbacks(bqVar.G);
        }
        if (bqVar.E != null) {
            htc htcVar = bqVar.H;
            if (htcVar != null) {
                htcVar.b();
            }
            htc a = rrc.a(bqVar.E);
            a.a(0.0f);
            bqVar.H = a;
            a.d(new rp(this, (byte) 2));
        }
        bqVar.y = null;
        ViewGroup viewGroup = bqVar.K;
        WeakHashMap weakHashMap = rrc.a;
        hrc.c(viewGroup);
        bqVar.w();
    }

    @Override // hja
    public final void C(aia aiaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((af1) aiaVar).a() + " " + str);
    }

    @Override // hja
    public final void D(aia aiaVar, String str) {
        af1 af1Var = (af1) aiaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + af1Var.a() + " " + str);
        Q(af1Var);
    }

    public final void F(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void G(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
        ((b40) this.c).a.post(new a40(this, j, (cu6) this.b, file, (byte) 1));
    }

    @Override // il0
    public final ne6 H(sz6 sz6Var) {
        Uri uri;
        byte[] bArr;
        v37 v37Var = (v37) this.c;
        if (v37Var != null && (((uri = (Uri) v37Var.c) != null && uri.equals(sz6Var.n)) || ((bArr = (byte[]) v37Var.b) != null && Arrays.equals(bArr, sz6Var.k)))) {
            ne6 ne6Var = (ne6) ((v37) this.c).d;
            ne6Var.getClass();
            return ne6Var;
        }
        ne6 H = ((il0) this.b).H(sz6Var);
        if (H == null) {
            return null;
        }
        this.c = new v37(sz6Var, H);
        return H;
    }

    public final boolean I(i9 i9Var, k87 k87Var) {
        ViewGroup viewGroup = ((bq) this.c).K;
        WeakHashMap weakHashMap = rrc.a;
        hrc.c(viewGroup);
        o9d o9dVar = (o9d) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) o9dVar.a;
        qpb h2 = o9dVar.h(i9Var);
        lva lvaVar = (lva) o9dVar.d;
        Menu menu = (Menu) lvaVar.get(k87Var);
        if (menu == null) {
            menu = new i97((Context) o9dVar.b, k87Var);
            lvaVar.put(k87Var, menu);
        }
        return callback.onPrepareActionMode(h2, menu);
    }

    public final void J(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        yu5 q = yu5.q(hashSet);
        hashSet.clear();
        wu5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            od3 od3Var = (od3) listIterator.next();
            od3Var.getClass();
            od3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void K(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void L(od3 od3Var) {
        ((HashSet) this.b).add(od3Var);
        if (((od3) this.c) != null) {
            return;
        }
        this.c = od3Var;
        a94 e2 = od3Var.b.e();
        od3Var.z = e2;
        md3 md3Var = od3Var.s;
        String str = nmc.a;
        e2.getClass();
        md3Var.getClass();
        md3Var.obtainMessage(1, new nd3(bh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    public final void M(ak2 ak2Var) {
        xj2 xj2Var;
        ak2 ak2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        v37 v37Var = (v37) this.b;
        ak2 ak2Var3 = (ak2) v37Var.c;
        if (gp.w()) {
            if (ak2Var3 != null) {
                ArrayList arrayList = ak2Var3.a;
                if (ak2Var != null && arrayList.size() == ak2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        zj2 e2 = ak2Var3.e(i);
                        zj2 e3 = ak2Var.e(i);
                        if (e2 == null) {
                            if (e3 == null) {
                            }
                        } else if (e3 != null && Objects.equals(e2.a, e3.a) && Objects.equals(e2.b, e3.b) && Objects.equals(e2.c, e3.c) && e2.d.equals(e3.d) && e2.e == e3.e && e2.f == e3.f) {
                        }
                    }
                    return;
                }
            } else if (ak2Var == null) {
                return;
            }
        }
        if (((uj2) v37Var.d) != null && ak2Var != null) {
            v37Var.k(ak2Var);
        }
        if (((uj2) v37Var.d) != null && (ak2Var2 = (ak2) v37Var.c) != null) {
            v37Var.h0(ak2Var2);
        }
        if (ak2Var != null && ak2Var.a.size() > 0 && !ak2Var.e(0).a.startsWith("audio/") && (xj2Var = (xj2) v37Var.b) != null) {
            xj2Var.k(null, null);
        }
        uj2 uj2Var = (uj2) v37Var.d;
        if (uj2Var != null && ak2Var != null) {
            uj2Var.d = ak2Var;
            uj2Var.g = 0;
            uj2Var.h = 0;
            uj2Var.p();
        }
        v37Var.c = ak2Var;
    }

    @Override // il0
    public final ne6 N(byte[] bArr) {
        byte[] bArr2;
        v37 v37Var = (v37) this.c;
        if (v37Var == null || (bArr2 = (byte[]) v37Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            ne6 N = ((il0) this.b).N(bArr);
            this.c = new v37(bArr, N);
            return N;
        }
        ne6 ne6Var = (ne6) ((v37) this.c).d;
        ne6Var.getClass();
        return ne6Var;
    }

    public final Drawable O(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = O(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public final dcc P(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                jqd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new or3();
            }
            if (i == iArr[i2]) {
                return ((v1a[]) this.c)[i2];
            }
            i2++;
        }
    }

    public final void Q(af1 af1Var) {
        v37 v37Var = (v37) this.b;
        if (af1Var != null) {
            j7f.e("Must be called from the main thread.");
            ui9 ui9Var = af1Var.j;
            String a = af1Var.a();
            if (TextUtils.isEmpty(a) || ui9Var == null) {
                return;
            }
            uj2 uj2Var = (uj2) v37Var.d;
            if (uj2Var == null || !TextUtils.equals(uj2Var.c.a(), a)) {
                v37Var.m0(new uj2(af1Var, (gja) this.c, ui9Var));
                j7f.e("Must be called from the main thread.");
                CastDevice castDevice = af1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer r0 = PhotoViewer.r0();
                xj2.h();
                if (r0.F == null || r0.f0 == null || !r0.V0()) {
                    return;
                }
                new m41(r0.f0, new s83()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? hi6.a0(null, null, 2131752061, str) : hi6.M0(2131752062, null)).j();
            }
        }
    }

    public final int R(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    @Override // pr2
    public final void Y0() {
        ir2 ir2Var = (ir2) this.c;
        ir2Var.r1.d.h3.O(true);
        ir2Var.q1.d.h3.O(true);
    }

    @Override // wn5
    public final w68 a(sn5 sn5Var, on5 on5Var) {
        ((yef) this.b).getClass();
        return new u37(new vn5(sn5Var, on5Var), (List) this.c, false, (byte) 26);
    }

    @Override // wn5
    public final w68 c() {
        return new u37(((yef) this.b).c(), (List) this.c, false, (byte) 26);
    }

    @Override // pr2
    public final void close() {
        ((ir2) this.c).j1.E(0);
    }

    @Override // uf9
    public final void e() {
        switch (this.a) {
            case 23:
                Point point = bm.q;
                if (point.x > point.y) {
                    ((om3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    @Override // hja
    public final void f(aia aiaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((af1) aiaVar).a() + " " + i);
        ((v37) this.b).m0(null);
    }

    @Override // uf9
    public final boolean g(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 23:
                om3 om3Var = (om3) this.c;
                if (view instanceof ki3) {
                    ki3 ki3Var = (ki3) view;
                    if (ki3Var.n2) {
                        om3Var.j5(ki3Var.getDialogId(), view);
                        return true;
                    }
                }
                cm3 cm3Var = om3Var.A0;
                if (cm3Var != null && cm3Var.getVisibility() == 0 && om3Var.A0.n) {
                    return false;
                }
                return om3Var.E4(view, i, f2, ((nm3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                tx3 tx3Var = (tx3) this.c;
                if (tx3Var.getParentActivity() != null && (view instanceof jj5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tx3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{hi6.M0(2131751557, null)}, new ox3(this, i, b));
                        tx3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // z59
    public final Object get() {
        Context context = (Context) ((xw5) this.b).a;
        d03 d03Var = (d03) ((xw5) this.c).a;
        context.getClass();
        d03Var.getClass();
        return hn4.a(suf.d, new kx8((Object) new e03((byte) 1), (byte) 7), vpe.a(d03Var), new gn4(context, (byte) 0));
    }

    @Override // uf9
    public final void h(float f2) {
        switch (this.a) {
            case 23:
                Point point = bm.q;
                if (point.x > point.y) {
                    ((om3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // pr2
    public final void i0(long j) {
        ((e) this.b).presentFragment(gw1.da(j));
        ((ir2) this.c).dismiss();
    }

    @Override // hja
    public final void j(aia aiaVar) {
        af1 af1Var = (af1) aiaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + af1Var.a());
        Q(af1Var);
    }

    public final void k(kc3 kc3Var) {
        synchronized (kc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new t40(this, kc3Var, (byte) 0));
        }
    }

    @Override // hja
    public final void l(aia aiaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((af1) aiaVar).a() + " " + i);
    }

    public final int m(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[ct8.F(i)][i2];
        if (i8 > 0) {
            return i8;
        }
        int i9 = i2 + 1;
        boolean z2 = i9 >= charSequence.length();
        int[] iArr = {1, 2};
        int i10 = 0;
        int i11 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i12 = 5;
        for (int i13 = 1; i10 <= i13; i13 = 1) {
            if (d(iArr[i10], i2, charSequence)) {
                int i14 = iArr[i10];
                if (i != i14) {
                    z = z2;
                    if (i14 == i13) {
                        i5 = 4;
                        str = "A";
                    } else if (i14 == 2) {
                        i5 = 4;
                        str = "B";
                    } else if (i14 != 3) {
                        i5 = 4;
                        if (i14 != 4) {
                            throw null;
                        }
                        str = "NONE";
                    } else {
                        i5 = 4;
                        str = "C";
                    }
                    if (str.equals("A")) {
                        i7 = 1;
                    } else if (str.equals("B")) {
                        i7 = 2;
                    } else if (str.equals("C")) {
                        i7 = 3;
                    } else if (str.equals("SHIFT")) {
                        i7 = i5;
                    } else if (str.equals("NONE")) {
                        i7 = 5;
                    } else {
                        gi6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i7 = 0;
                    }
                    i6 = 2;
                } else {
                    z = z2;
                    i5 = 4;
                    i6 = 1;
                    i7 = 5;
                }
                if (!z) {
                    i6 += m(iArr[i10], i9, charSequence);
                }
                if (i6 < i11) {
                    i11 = i6;
                    i12 = i7;
                }
                if (i == iArr[(i10 + 1) % 2]) {
                    int m = !z ? m(i, i9, charSequence) + 2 : 2;
                    if (m < i11) {
                        i11 = m;
                        i12 = i5;
                    }
                }
            } else {
                z = z2;
            }
            i10++;
            z2 = z;
        }
        if (d(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            int i15 = i2 + (charSequence.charAt(i2) == 241 ? 1 : 2);
            if (i15 < charSequence.length()) {
                i3 += m(3, i15, charSequence);
            }
            if (i3 < i11) {
                i11 = i3;
                i12 = i4;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            km4.f(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[ct8.F(i)][i2] = i11;
        ((int[][]) this.c)[ct8.F(i)][i2] = i12;
        return i11;
    }

    @Override // ql7
    public final void n(boolean z) {
        v91 v91Var = ((t91) this.c).b;
        v91Var.y.finishFragment();
        gw1 gw1Var = (gw1) this.b;
        y91 y91Var = v91Var.y;
        gw1Var.j6(y91Var.Q, y91Var.R + 86400, z);
    }

    public final byte[] o(d84 d84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(d84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(d84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(d84Var.c);
            dataOutputStream.writeLong(d84Var.d);
            dataOutputStream.write(d84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            prb.c(e2);
            return null;
        }
    }

    public final void p() {
        i62 i62Var = (i62) this.c;
        if (i62Var.V0 == this.b) {
            i62Var.V0 = null;
            i62Var.U0 = false;
        }
    }

    public final gp7 q(int i, long j, boolean z) {
        yv9 yv9Var = (yv9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray y = yv9Var.y(j, 0L);
        gp7 gp7Var = (gp7) (y != null ? y.get(j2) : null);
        if (gp7Var != null || !z) {
            return gp7Var;
        }
        gp7 gp7Var2 = new gp7();
        yv9Var.J(j, 0L, j2, gp7Var2);
        return gp7Var2;
    }

    @Override // hja
    public final void r(aia aiaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((af1) aiaVar).a());
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        o13 o13Var = (o13) this.c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean booleanValue = bool.booleanValue();
            k93 k93Var = o13Var.b;
            if (booleanValue) {
                k93Var.h.trySetResult(null);
                return ((Task) this.b).onSuccessTask((y23) o13Var.e.b, new pv2(this));
            }
            prb.b("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        gh4 gh4Var = o13Var.g;
        Iterator it = gh4.g(((File) gh4Var.c).listFiles(o13.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        gh4 gh4Var2 = o13Var.m.b.b;
        w23.b(gh4.g(((File) gh4Var2.e).listFiles()));
        w23.b(gh4.g(((File) gh4Var2.f).listFiles()));
        w23.b(gh4.g(((File) gh4Var2.h).listFiles()));
        o13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    bl0 bl0Var = (bl0) this.c;
                    if (bl0Var == null) {
                        bl0Var = ((v37) this.b).I();
                        this.c = bl0Var;
                    }
                    return bl0Var.toString();
                } catch (av7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override // hja
    public final void u(aia aiaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((af1) aiaVar).a() + " " + z);
    }

    public final boolean v(CharSequence charSequence, int i, int i2, q04 q04Var) {
        if (q04Var.c == 0) {
            ae3 ae3Var = (ae3) this.c;
            nm7 b = q04Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            ae3Var.getClass();
            ThreadLocal threadLocal = ae3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = ae3Var.a;
            String sb2 = sb.toString();
            int i3 = t38.a;
            q04Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return q04Var.c == 2;
    }

    @Override // hja
    public final void w(aia aiaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((af1) aiaVar).a() + " " + i);
    }

    public final boolean x() {
        return ((uj2) ((v37) this.b).d) != null;
    }

    @Override // hja
    public final void y(aia aiaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((af1) aiaVar).a() + " " + i);
    }

    public void z(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        bn9 v = bn9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable p = v.p(0);
        if (p != null) {
            if (p instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) p;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable O = O(animationDrawable.getFrame(i2), true);
                    O.setLevel(10000);
                    animationDrawable2.addFrame(O, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                p = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(p);
        }
        Drawable p2 = v.p(1);
        if (p2 != null) {
            absSeekBar.setProgressDrawable(O(p2, false));
        }
        v.z();
    }

    private final void B() {
    }

    private final void E(float f2) {
    }

    public /* synthetic */ vj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ vj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ vj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ vj2(byte b, boolean z) {
        this.a = b;
    }

    public vj2(Context context) {
        this.a = (byte) 22;
        this.b = context;
        this.c = null;
    }

    public vj2(gh4 gh4Var) {
        this.a = (byte) 2;
        this.b = gh4Var;
        this.c = f;
    }

    public vj2(aa3 aa3Var) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 0);
        w41Var.c = new utf((byte) 17);
        this.c = w41Var;
        this.b = aa3Var;
    }

    public vj2(o9d o9dVar, bm2 bm2Var, ae3 ae3Var) {
        this.a = (byte) 25;
        this.b = o9dVar;
        this.c = ae3Var;
    }

    public vj2(Handler handler, x40 x40Var) {
        this.a = (byte) 7;
        if (x40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = x40Var;
    }

    public vj2(lg3 lg3Var) {
        this.a = (byte) 21;
        this.c = lg3Var;
    }

    public vj2(tx3 tx3Var) {
        this.a = (byte) 24;
        this.c = tx3Var;
        this.b = new Rect();
    }
}
