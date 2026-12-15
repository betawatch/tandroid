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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class vj2 implements kja, il0, tl7, pr2, SuccessContinuation, xf9, zn5, b69 {
    public static volatile vj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final yle f = new yle();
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
                this.b = new bw9((byte) 12);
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
                n7f.e("Must be called from the main thread.");
                jja jjaVar = c.c;
                jjaVar.getClass();
                try {
                    lqd lqdVar = jjaVar.a;
                    old oldVar = new old(p32Var);
                    Parcel R = lqdVar.R();
                    ewd.d(R, oldVar);
                    lqdVar.V(R, 4);
                } catch (RemoteException e2) {
                    jja.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", lqd.class.getSimpleName());
                }
                this.b = new y37((byte) 23);
                jja b3 = c.b();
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
        int F = ft8.F(i);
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
        gic[] gicVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (gicVarArr = (gic[]) editable.getSpans(selectionStart, selectionEnd, gic.class)) != null && gicVarArr.length > 0) {
                for (gic gicVar : gicVarArr) {
                    int spanStart = editable.getSpanStart(gicVar);
                    int spanEnd = editable.getSpanEnd(gicVar);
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
    public static boolean t(n04 n04Var, Editable editable, int i, int i2, boolean z) {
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
                gic[] gicVarArr = (gic[]) editable.getSpans(selectionStart, min, gic.class);
                if (gicVarArr != null && gicVarArr.length > 0) {
                    for (gic gicVar : gicVarArr) {
                        int spanStart = editable.getSpanStart(gicVar);
                        int spanEnd = editable.getSpanEnd(gicVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    n04Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    n04Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public final void A(i9 i9Var) {
        s9d s9dVar = (s9d) this.b;
        ((ActionMode.Callback) s9dVar.a).onDestroyActionMode(s9dVar.h(i9Var));
        bq bqVar = (bq) this.c;
        if (bqVar.F != null) {
            bqVar.f.getDecorView().removeCallbacks(bqVar.G);
        }
        if (bqVar.E != null) {
            ltc ltcVar = bqVar.H;
            if (ltcVar != null) {
                ltcVar.b();
            }
            ltc a = vrc.a(bqVar.E);
            a.a(0.0f);
            bqVar.H = a;
            a.d(new rp(this, (byte) 2));
        }
        bqVar.y = null;
        ViewGroup viewGroup = bqVar.K;
        WeakHashMap weakHashMap = vrc.a;
        lrc.c(viewGroup);
        bqVar.w();
    }

    @Override // kja
    public final void C(dia diaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((af1) diaVar).a() + " " + str);
    }

    @Override // kja
    public final void D(dia diaVar, String str) {
        af1 af1Var = (af1) diaVar;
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
        ((b40) this.c).a.post(new a40(this, j, (fu6) this.b, file, (byte) 1));
    }

    @Override // il0
    public final qe6 H(vz6 vz6Var) {
        Uri uri;
        byte[] bArr;
        y37 y37Var = (y37) this.c;
        if (y37Var != null && (((uri = (Uri) y37Var.c) != null && uri.equals(vz6Var.n)) || ((bArr = (byte[]) y37Var.b) != null && Arrays.equals(bArr, vz6Var.k)))) {
            qe6 qe6Var = (qe6) ((y37) this.c).d;
            qe6Var.getClass();
            return qe6Var;
        }
        qe6 H = ((il0) this.b).H(vz6Var);
        if (H == null) {
            return null;
        }
        this.c = new y37(vz6Var, H);
        return H;
    }

    public final boolean I(i9 i9Var, n87 n87Var) {
        ViewGroup viewGroup = ((bq) this.c).K;
        WeakHashMap weakHashMap = vrc.a;
        lrc.c(viewGroup);
        s9d s9dVar = (s9d) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) s9dVar.a;
        wpb h2 = s9dVar.h(i9Var);
        ova ovaVar = (ova) s9dVar.d;
        Menu menu = (Menu) ovaVar.get(n87Var);
        if (menu == null) {
            menu = new l97((Context) s9dVar.b, n87Var);
            ovaVar.put(n87Var, menu);
        }
        return callback.onPrepareActionMode(h2, menu);
    }

    public final void J(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        bv5 q = bv5.q(hashSet);
        hashSet.clear();
        zu5 listIterator = q.listIterator(0);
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
        b94 e2 = od3Var.b.e();
        od3Var.z = e2;
        md3 md3Var = od3Var.s;
        String str = smc.a;
        e2.getClass();
        md3Var.getClass();
        md3Var.obtainMessage(1, new nd3(eh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    public final void M(ak2 ak2Var) {
        xj2 xj2Var;
        ak2 ak2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        y37 y37Var = (y37) this.b;
        ak2 ak2Var3 = (ak2) y37Var.c;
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
        if (((uj2) y37Var.d) != null && ak2Var != null) {
            y37Var.k(ak2Var);
        }
        if (((uj2) y37Var.d) != null && (ak2Var2 = (ak2) y37Var.c) != null) {
            y37Var.h0(ak2Var2);
        }
        if (ak2Var != null && ak2Var.a.size() > 0 && !ak2Var.e(0).a.startsWith("audio/") && (xj2Var = (xj2) y37Var.b) != null) {
            xj2Var.k(null, null);
        }
        uj2 uj2Var = (uj2) y37Var.d;
        if (uj2Var != null && ak2Var != null) {
            uj2Var.d = ak2Var;
            uj2Var.g = 0;
            uj2Var.h = 0;
            uj2Var.p();
        }
        y37Var.c = ak2Var;
    }

    @Override // il0
    public final qe6 N(byte[] bArr) {
        byte[] bArr2;
        y37 y37Var = (y37) this.c;
        if (y37Var == null || (bArr2 = (byte[]) y37Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            qe6 N = ((il0) this.b).N(bArr);
            this.c = new y37(bArr, N);
            return N;
        }
        qe6 qe6Var = (qe6) ((y37) this.c).d;
        qe6Var.getClass();
        return qe6Var;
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

    public final hcc P(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                nqd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new pr3();
            }
            if (i == iArr[i2]) {
                return ((y1a[]) this.c)[i2];
            }
            i2++;
        }
    }

    public final void Q(af1 af1Var) {
        y37 y37Var = (y37) this.b;
        if (af1Var != null) {
            n7f.e("Must be called from the main thread.");
            xi9 xi9Var = af1Var.j;
            String a = af1Var.a();
            if (TextUtils.isEmpty(a) || xi9Var == null) {
                return;
            }
            uj2 uj2Var = (uj2) y37Var.d;
            if (uj2Var == null || !TextUtils.equals(uj2Var.c.a(), a)) {
                y37Var.m0(new uj2(af1Var, (jja) this.c, xi9Var));
                n7f.e("Must be called from the main thread.");
                CastDevice castDevice = af1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer r0 = PhotoViewer.r0();
                xj2.h();
                if (r0.F == null || r0.f0 == null || !r0.V0()) {
                    return;
                }
                new m41(r0.f0, new s83()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? ki6.a0(null, null, 2131752061, str) : ki6.M0(2131752062, null)).j();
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

    @Override // zn5
    public final z68 a(vn5 vn5Var, rn5 rn5Var) {
        ((cff) this.b).getClass();
        return new x37(new yn5(vn5Var, rn5Var), (List) this.c, false, (byte) 26);
    }

    @Override // zn5
    public final z68 c() {
        return new x37(((cff) this.b).c(), (List) this.c, false, (byte) 26);
    }

    @Override // pr2
    public final void close() {
        ((ir2) this.c).j1.E(0);
    }

    @Override // xf9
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

    @Override // kja
    public final void f(dia diaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((af1) diaVar).a() + " " + i);
        ((y37) this.b).m0(null);
    }

    @Override // xf9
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
                ux3 ux3Var = (ux3) this.c;
                if (ux3Var.getParentActivity() != null && (view instanceof mj5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ux3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131751557, null)}, new px3(this, i, b));
                        ux3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // c69
    public final Object get() {
        Context context = (Context) ((ax5) this.b).a;
        d03 d03Var = (d03) ((ax5) this.c).a;
        context.getClass();
        d03Var.getClass();
        return in4.a(wuf.d, new nx8((Object) new e03((byte) 1), (byte) 7), zpe.a(d03Var), new hn4(context, (byte) 0));
    }

    @Override // xf9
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

    @Override // kja
    public final void j(dia diaVar) {
        af1 af1Var = (af1) diaVar;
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

    @Override // kja
    public final void l(dia diaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((af1) diaVar).a() + " " + i);
    }

    public final int m(int i, int i2, CharSequence charSequence) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        String str;
        int i8 = ((int[][]) this.b)[ft8.F(i)][i2];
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
                        ji6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
            lm4.f(charSequence.charAt(i2), "Bad character in input: ASCII value=");
            return 0;
        }
        ((int[][]) this.b)[ft8.F(i)][i2] = i11;
        ((int[][]) this.c)[ft8.F(i)][i2] = i12;
        return i11;
    }

    @Override // tl7
    public final void n(boolean z) {
        v91 v91Var = ((t91) this.c).b;
        v91Var.y.finishFragment();
        gw1 gw1Var = (gw1) this.b;
        y91 y91Var = v91Var.y;
        gw1Var.j6(y91Var.Q, y91Var.R + 86400, z);
    }

    public final byte[] o(e84 e84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(e84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(e84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(e84Var.c);
            dataOutputStream.writeLong(e84Var.d);
            dataOutputStream.write(e84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            vrb.c(e2);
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

    public final jp7 q(int i, long j, boolean z) {
        bw9 bw9Var = (bw9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray y = bw9Var.y(j, 0L);
        jp7 jp7Var = (jp7) (y != null ? y.get(j2) : null);
        if (jp7Var != null || !z) {
            return jp7Var;
        }
        jp7 jp7Var2 = new jp7();
        bw9Var.J(j, 0L, j2, jp7Var2);
        return jp7Var2;
    }

    @Override // kja
    public final void r(dia diaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((af1) diaVar).a());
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
            vrb.b("An invalid data collection token was used.");
            return null;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        hh4 hh4Var = o13Var.g;
        Iterator it = hh4.g(((File) hh4Var.c).listFiles(o13.r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        hh4 hh4Var2 = o13Var.m.b.b;
        w23.b(hh4.g(((File) hh4Var2.e).listFiles()));
        w23.b(hh4.g(((File) hh4Var2.f).listFiles()));
        w23.b(hh4.g(((File) hh4Var2.h).listFiles()));
        o13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    bl0 bl0Var = (bl0) this.c;
                    if (bl0Var == null) {
                        bl0Var = ((y37) this.b).I();
                        this.c = bl0Var;
                    }
                    return bl0Var.toString();
                } catch (dv7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override // kja
    public final void u(dia diaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((af1) diaVar).a() + " " + z);
    }

    public final boolean v(CharSequence charSequence, int i, int i2, r04 r04Var) {
        if (r04Var.c == 0) {
            ae3 ae3Var = (ae3) this.c;
            qm7 b = r04Var.b();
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
            int i3 = w38.a;
            r04Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return r04Var.c == 2;
    }

    @Override // kja
    public final void w(dia diaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((af1) diaVar).a() + " " + i);
    }

    public final boolean x() {
        return ((uj2) ((y37) this.b).d) != null;
    }

    @Override // kja
    public final void y(dia diaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((af1) diaVar).a() + " " + i);
    }

    public void z(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        en9 v = en9.v(absSeekBar.getContext(), attributeSet, e, i);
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

    public vj2(hh4 hh4Var) {
        this.a = (byte) 2;
        this.b = hh4Var;
        this.c = f;
    }

    public vj2(aa3 aa3Var) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 0);
        w41Var.c = new ytf((byte) 17);
        this.c = w41Var;
        this.b = aa3Var;
    }

    public vj2(s9d s9dVar, bm2 bm2Var, ae3 ae3Var) {
        this.a = (byte) 25;
        this.b = s9dVar;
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

    public vj2(ux3 ux3Var) {
        this.a = (byte) 24;
        this.c = ux3Var;
        this.b = new Rect();
    }
}
