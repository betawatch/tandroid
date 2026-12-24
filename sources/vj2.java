// default package

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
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
import android.widget.EditText;
import android.widget.FrameLayout;
import com.google.android.gms.cast.CastDevice;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class vj2 implements gla, re2, ft9, v93, v81, xw3, ko5 {
    public static volatile vj2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final gpe f = new gpe();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public vj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 10:
                this.b = new vx9((byte) 13);
                this.c = new SparseIntArray();
                break;
            case 27:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                se1 c = se1.c(a.b);
                i32 i32Var = new i32((byte) 12);
                c.getClass();
                raf.e("Must be called from the main thread.");
                fla flaVar = c.c;
                flaVar.getClass();
                try {
                    ttd ttdVar = flaVar.a;
                    wod wodVar = new wod(i32Var);
                    Parcel R = ttdVar.R();
                    ozd.d(R, wodVar);
                    ttdVar.V(R, 4);
                } catch (RemoteException e2) {
                    fla.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", ttd.class.getSimpleName());
                }
                this.b = new b57((byte) 24);
                fla b2 = c.b();
                this.c = b2;
                b2.a(this);
                e0(b2.c());
                break;
        }
    }

    public static vj2 K() {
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
    public static boolean L(n04 n04Var, Editable editable, int i, int i2, boolean z) {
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
                ukc[] ukcVarArr = (ukc[]) editable.getSpans(selectionStart, min, ukc.class);
                if (ukcVarArr != null && ukcVarArr.length > 0) {
                    for (ukc ukcVar : ukcVarArr) {
                        int spanStart = editable.getSpanStart(ukcVar);
                        int spanEnd = editable.getSpanEnd(ukcVar);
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vj2 b(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                e = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new vj2((Object) fileChannel, (Object) fileLock, (byte) 19);
        } catch (IOException e4) {
            e = e4;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            e = e5;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            e = e6;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static boolean z(Editable editable, KeyEvent keyEvent, boolean z) {
        ukc[] ukcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ukcVarArr = (ukc[]) editable.getSpans(selectionStart, selectionEnd, ukc.class)) != null && ukcVarArr.length > 0) {
                for (ukc ukcVar : ukcVarArr) {
                    int spanStart = editable.getSpanStart(ukcVar);
                    int spanEnd = editable.getSpanEnd(ukcVar);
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

    public final void A(fc3 fc3Var) {
        synchronized (fc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new t40(this, fc3Var, (byte) 0));
        }
    }

    @Override // ft9
    public final void B() {
        l92 l92Var = (l92) this.c;
        if (l92Var.getCurrentItemTop() != l92Var.U) {
            l92Var.d.q1(l92Var, 0);
        }
        l92Var.y0();
        l92Var.t0();
    }

    @Override // gla
    public final void C(zja zjaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((we1) zjaVar).a() + " " + str);
    }

    @Override // gla
    public final void D(zja zjaVar, String str) {
        we1 we1Var = (we1) zjaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + we1Var.a() + " " + str);
        e0(we1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList E() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        cq6 cq6Var = (cq6) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) cq6Var.b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new bt2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // ft9
    public final void F(vl0 vl0Var) {
        l92 l92Var = (l92) this.c;
        u22 u22Var = l92Var.d;
        e eVar = u22Var.k1;
        if (eVar == null || vl0Var == null || !(vl0Var.b instanceof TL_iv.pageBlockMap) || !bm.L1(eVar)) {
            return;
        }
        u22 u22Var2 = new u22(l92Var.getContext(), u22Var.k1, false, false, false, null);
        u22Var2.d3 = new gpe();
        u22Var2.Q0 = true;
        u22Var2.B2.setVisibility(8);
        u22Var2.v4 = new cf((Object) l92Var, (Object) vl0Var, (Object) u22Var2, (byte) 26);
        u22Var2.v0();
        u22Var2.show();
    }

    @Override // ft9
    public final void G(int i) {
        l92 l92Var = (l92) this.c;
        l92Var.d.q1(l92Var, i);
        l92Var.y0();
        l92Var.t0();
    }

    public final byte[] H(b84 b84Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(b84Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(b84Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(b84Var.c);
            dataOutputStream.writeLong(b84Var.d);
            dataOutputStream.write(b84Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            cub.c(e2);
            return null;
        }
    }

    public final lq7 I(int i, long j, boolean z) {
        vx9 vx9Var = (vx9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray Z = vx9Var.Z(j, 0L);
        lq7 lq7Var = (lq7) (Z != null ? Z.get(j2) : null);
        if (lq7Var != null || !z) {
            return lq7Var;
        }
        lq7 lq7Var2 = new lq7();
        vx9Var.e0(j, 0L, j2, lq7Var2);
        return lq7Var2;
    }

    public final za4 J(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((tc3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (za4) a.newInstance(objArr);
        } catch (Exception e3) {
            xu3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final boolean M(CharSequence charSequence, int i, int i2, r04 r04Var) {
        if (r04Var.c == 0) {
            ud3 ud3Var = (ud3) this.c;
            sn7 b = r04Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            ud3Var.getClass();
            ThreadLocal threadLocal = ud3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = ud3Var.a;
            String sb2 = sb.toString();
            int i3 = l58.a;
            r04Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return r04Var.c == 2;
    }

    public final boolean N() {
        return ((uj2) ((b57) this.b).d) != null;
    }

    public void O(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        on9 G = on9.G(absSeekBar.getContext(), attributeSet, e, i);
        Drawable x = G.x(0);
        if (x != null) {
            if (x instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) x;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable b0 = b0(animationDrawable.getFrame(i2), true);
                    b0.setLevel(10000);
                    animationDrawable2.addFrame(b0, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                x = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(x);
        }
        Drawable x2 = G.x(1);
        if (x2 != null) {
            absSeekBar.setProgressDrawable(b0(x2, false));
        }
        G.M();
    }

    public final void P(i9 i9Var) {
        xcd xcdVar = (xcd) this.b;
        ((ActionMode.Callback) xcdVar.a).onDestroyActionMode(xcdVar.h(i9Var));
        bq bqVar = (bq) this.c;
        if (bqVar.F != null) {
            bqVar.f.getDecorView().removeCallbacks(bqVar.G);
        }
        if (bqVar.E != null) {
            swc swcVar = bqVar.H;
            if (swcVar != null) {
                swcVar.b();
            }
            swc a = cvc.a(bqVar.E);
            a.a(0.0f);
            bqVar.H = a;
            a.d(new rp(this, (byte) 2));
        }
        bqVar.y = null;
        ViewGroup viewGroup = bqVar.K;
        WeakHashMap weakHashMap = cvc.a;
        suc.c(viewGroup);
        bqVar.w();
    }

    public final void Q(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    @Override // ft9
    public final void R(gt9 gt9Var, View view) {
        l92 l92Var = (l92) this.c;
        g16 g16Var = new g16(l92Var, (k0c) this.b, view, false, false, true);
        g16Var.h0 = true;
        e eVar = l92Var.d.k1;
        l92Var.getContext();
        l92Var.T = ut9.b(g16Var, eVar, gt9Var, true);
    }

    public final void S(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
        ((b40) this.c).a.post(new a40(this, j, (gv6) this.b, file, (byte) 1));
    }

    public final boolean T(i9 i9Var, p97 p97Var) {
        ViewGroup viewGroup = ((bq) this.c).K;
        WeakHashMap weakHashMap = cvc.a;
        suc.c(viewGroup);
        xcd xcdVar = (xcd) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) xcdVar.a;
        csb h2 = xcdVar.h(i9Var);
        nxa nxaVar = (nxa) xcdVar.d;
        Menu menu = (Menu) nxaVar.get(p97Var);
        if (menu == null) {
            menu = new na7((Context) xcdVar.b, p97Var);
            nxaVar.put(p97Var, menu);
        }
        return callback.onPrepareActionMode(h2, menu);
    }

    public final void U(xr4 xr4Var) {
        ik0 ik0Var = (ik0) this.c;
        oq9 oq9Var = (oq9) this.b;
        int i = xr4Var.b;
        if (i == 0) {
            ik0Var.execute(new y4e(oq9Var, xr4Var.a, (byte) 3));
        } else {
            ik0Var.execute(new pw(oq9Var, i));
        }
    }

    public final void V(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    @Override // ft9
    public final void W() {
        mt9 mt9Var = ((l92) this.c).L;
        if (mt9Var != null) {
            mt9Var.e(false, true);
            int i = mt9Var.c0;
            mt9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // ft9
    public final g16 X(View view) {
        l92 l92Var = (l92) this.c;
        g16 g16Var = new g16(l92Var, (k0c) this.b, view, false, false, true);
        l92Var.T = g16Var;
        return g16Var;
    }

    public final void Y() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override // ft9
    public final void Z() {
        l92 l92Var = (l92) this.c;
        l92Var.v0();
        l92Var.w0();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // ft9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(float f2) {
        boolean z;
        mt9 mt9Var = ((l92) this.c).L;
        if (mt9Var != null) {
            FrameLayout frameLayout = mt9Var.I;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    mt9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            mt9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    public final void a0(ak2 ak2Var) {
        xj2 xj2Var;
        ak2 ak2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        b57 b57Var = (b57) this.b;
        ak2 ak2Var3 = (ak2) b57Var.c;
        if (gp.w()) {
            if (ak2Var3 != null) {
                ArrayList arrayList = ak2Var3.a;
                if (ak2Var != null && arrayList.size() == ak2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        zj2 c = ak2Var3.c(i);
                        zj2 c2 = ak2Var.c(i);
                        if (c == null) {
                            if (c2 == null) {
                            }
                        } else if (c2 != null && Objects.equals(c.a, c2.a) && Objects.equals(c.b, c2.b) && Objects.equals(c.c, c2.c) && c.d.equals(c2.d) && c.e == c2.e && c.f == c2.f) {
                        }
                    }
                    return;
                }
            } else if (ak2Var == null) {
                return;
            }
        }
        if (((uj2) b57Var.d) != null && ak2Var != null) {
            b57Var.g(ak2Var);
        }
        if (((uj2) b57Var.d) != null && (ak2Var2 = (ak2) b57Var.c) != null) {
            b57Var.k0(ak2Var2);
        }
        if (ak2Var != null && ak2Var.a.size() > 0 && !ak2Var.c(0).a.startsWith("audio/") && (xj2Var = (xj2) b57Var.b) != null) {
            xj2Var.k(null, null);
        }
        uj2 uj2Var = (uj2) b57Var.d;
        if (uj2Var != null && ak2Var != null) {
            uj2Var.d = ak2Var;
            uj2Var.g = 0;
            uj2Var.h = 0;
            uj2Var.p();
        }
        b57Var.c = ak2Var;
    }

    public final Drawable b0(Drawable drawable, boolean z) {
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
            drawableArr[i] = b0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    @Override // ft9
    public final void c(dx9 dx9Var, String str) {
        l92 l92Var = (l92) this.c;
        qac qacVar = l92Var.M;
        if (qacVar == null) {
            k0c k0cVar = (k0c) this.b;
            qacVar = new qac(new g92((Object) this, (Object) k0cVar, (byte) 0), k0cVar);
            l92Var.M = qacVar;
        }
        qacVar.k(dx9Var, str);
    }

    public final wec c0(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                rtd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new sr3();
            }
            if (i == iArr[i2]) {
                return ((r3a[]) this.c)[i2];
            }
            i2++;
        }
    }

    @Override // v93
    public final x93 createDataSource() {
        return new gd3((Context) this.b, ((sl4) this.c).createDataSource());
    }

    @Override // v81
    public final void d(c81 c81Var, l81 l81Var, boolean z) {
        wh3 wh3Var = (wh3) this.c;
        vh3 vh3Var = wh3Var.O1;
        if (l81Var != null) {
            ((m81) this.b).i(l81Var);
            wh3Var.V1.e();
            m81 m81Var = wh3Var.X1;
            x95[] x95VarArr = wh3Var.S1;
            dj2[] dj2VarArr = wh3Var.T1;
            dj2 dj2Var = dj2VarArr[0];
            if (dj2Var != null) {
                x95 x95Var = x95VarArr[0];
                boolean z2 = m81Var.m;
                x95Var.b = z2;
                dj2Var.c(z2, true);
            }
            dj2 dj2Var2 = dj2VarArr[1];
            if (dj2Var2 != null) {
                x95 x95Var2 = x95VarArr[1];
                boolean z3 = m81Var.n;
                x95Var2.b = z3;
                dj2Var2.c(z3, true);
            }
            dj2 dj2Var3 = dj2VarArr[2];
            if (dj2Var3 != null) {
                x95 x95Var3 = x95VarArr[2];
                boolean z4 = m81Var.o;
                x95Var3.b = z4;
                dj2Var3.c(z4, true);
            }
            dj2 dj2Var4 = dj2VarArr[3];
            if (dj2Var4 != null) {
                x95 x95Var4 = x95VarArr[3];
                boolean z5 = m81Var.p;
                x95Var4.b = z5;
                dj2Var4.c(z5, true);
            }
            dj2 dj2Var5 = dj2VarArr[4];
            if (dj2Var5 != null) {
                x95 x95Var5 = x95VarArr[4];
                boolean z6 = m81Var.q;
                x95Var5.b = z6;
                dj2Var5.c(z6, true);
            }
            wh3Var.R1.a(vh3Var.d(), true);
            vh3Var.c(true);
        }
    }

    @Override // ft9
    public final void d0(et9 et9Var, View view) {
        l92 l92Var = (l92) this.c;
        g16 g16Var = new g16(l92Var, (k0c) this.b, view, false, false, true);
        g16Var.h0 = true;
        l92Var.T = ut9.c(g16Var, l92Var.d.k1, l92Var.getContext(), (k0c) this.b, et9Var, true);
    }

    @Override // re2
    public final void dismiss() {
        switch (this.a) {
            case 14:
                ((g16) this.b).v();
                break;
            default:
                ((wh3) this.c).dismiss();
                break;
        }
    }

    @Override // ko5
    public final q88 e(go5 go5Var, co5 co5Var) {
        ((kif) this.b).getClass();
        return new a57(new jo5(go5Var, co5Var), (List) this.c, false, (byte) 27);
    }

    public final void e0(we1 we1Var) {
        b57 b57Var = (b57) this.b;
        if (we1Var != null) {
            raf.e("Must be called from the main thread.");
            sk9 sk9Var = we1Var.j;
            String a = we1Var.a();
            if (TextUtils.isEmpty(a) || sk9Var == null) {
                return;
            }
            uj2 uj2Var = (uj2) b57Var.d;
            if (uj2Var == null || !TextUtils.equals(uj2Var.c.a(), a)) {
                b57Var.q0(new uj2(we1Var, (fla) this.c, sk9Var));
                raf.e("Must be called from the main thread.");
                CastDevice castDevice = we1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer s0 = PhotoViewer.s0();
                xj2.h();
                if (s0.F == null || s0.f0 == null || !s0.W0()) {
                    return;
                }
                new j41(s0.f0, new n83()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? wi6.a0(null, null, 2131752058, str) : wi6.M0(2131752059, null)).j();
            }
        }
    }

    @Override // gla
    public final void f(zja zjaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((we1) zjaVar).a() + " " + i);
        ((b57) this.b).q0(null);
    }

    public final int f0(int i) {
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

    @Override // gla
    public final void h(zja zjaVar) {
        we1 we1Var = (we1) zjaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + we1Var.a());
        e0(we1Var);
    }

    @Override // ft9
    public final void i(int i) {
        ((l92) this.c).k0(74, i);
    }

    @Override // gla
    public final void j(zja zjaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((we1) zjaVar).a() + " " + i);
    }

    @Override // gla
    public final void k(zja zjaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((we1) zjaVar).a());
    }

    @Override // re2
    public final void l() {
        ((g16) this.b).v();
        zv1 zv1Var = (zv1) this.c;
        zv1Var.Kc(true);
        j41.A(zv1Var, zv1Var.getMessagesController().r2(zv1Var.m6, zv1Var.c(), null), zv1Var.Ia).j();
    }

    @Override // gla
    public final void m(zja zjaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((we1) zjaVar).a() + " " + z);
    }

    @Override // re2
    public final void n() {
        ((g16) this.b).v();
        zv1 zv1Var = (zv1) this.c;
        if (zv1Var.m6 == 0 || zv1Var.h4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zv1Var.m6);
        if (zv1Var.c() != 0) {
            bundle.putLong("topic_id", zv1Var.c());
        }
        zv1Var.presentFragment(new b69(bundle, zv1Var.Ia));
    }

    @Override // re2
    public final void o() {
        int i;
        ((g16) this.b).v();
        zv1 zv1Var = (zv1) this.c;
        i = ((e) zv1Var).currentAccount;
        SharedPreferences sharedPreferences = pk7.u1(i).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + vy7.p(zv1Var.m6, zv1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + vy7.p(zv1Var.m6, zv1Var.c(), false), z2).apply();
        if (j41.a(zv1Var)) {
            j41.S(z ? 1 : 0, zv1Var.getResourceProvider(), zv1Var).j();
        }
        zv1Var.Dd(false);
    }

    @Override // ft9
    public final void onContentChanged() {
        l92 l92Var = (l92) this.c;
        mt9 mt9Var = l92Var.L;
        if (mt9Var != null) {
            mt9Var.setSendLoading(l92Var.K.q3());
        }
        l92Var.s0(true);
        l92Var.w0();
        b92 b92Var = l92Var.m0;
        bm.r(b92Var);
        bm.h3(b92Var, 1000L);
    }

    @Override // xw3
    public final void p() {
        ((qw3) this.c).b(((zw3) this.b).getText());
    }

    @Override // ko5
    public final q88 q() {
        return new a57(((kif) this.b).q(), (List) this.c, false, (byte) 27);
    }

    @Override // ft9
    public final void r() {
        l92 l92Var = (l92) this.c;
        ht9 ht9Var = l92Var.K;
        mt9 mt9Var = l92Var.L;
        if (mt9Var != null) {
            vs9 vs9Var = ht9Var.v3;
            int i = (vs9Var != null && vs9Var.w() && ht9Var.M4()) ? 1 : 0;
            if (mt9Var.b0 == 2) {
                mt9Var.c0 = i;
            } else {
                mt9Var.g(i, true);
            }
            if (i != 0) {
                l92Var.u0();
            }
        }
        l92Var.x0();
    }

    @Override // re2
    public final void t(int i) {
        ((g16) this.b).v();
        zv1 zv1Var = (zv1) this.c;
        if (i != 0) {
            zv1Var.getNotificationsController().H(zv1Var.m6, i, zv1Var.c());
            if (j41.a(zv1Var)) {
                j41.z(zv1Var, 5, i, zv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (zv1Var.getMessagesController().r2(zv1Var.m6, zv1Var.c(), null)) {
            zv1Var.Kc(true);
        }
        if (j41.a(zv1Var)) {
            j41.z(zv1Var, 4, i, zv1Var.getResourceProvider()).j();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    al0 al0Var = (al0) this.c;
                    if (al0Var == null) {
                        al0Var = ((b57) this.b).J();
                        this.c = al0Var;
                    }
                    return al0Var.toString();
                } catch (gw7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u() {
        String str = (String) this.b;
        try {
            new File((File) ((eh4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // gla
    public final void v(zja zjaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((we1) zjaVar).a() + " " + i);
    }

    @Override // ft9
    public final void w() {
        mt9 mt9Var = ((l92) this.c).L;
        if (mt9Var != null) {
            int i = mt9Var.b0;
            if (i == 2) {
                i = 0;
            }
            mt9Var.c0 = i;
            mt9Var.e(false, false);
            mt9Var.g(2, true);
        }
    }

    @Override // ft9
    public final void x(wq9 wq9Var, boolean z) {
        ((l92) this.c).d.A0(wq9Var, z);
    }

    @Override // gla
    public final void y(zja zjaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((we1) zjaVar).a() + " " + i);
    }

    @Override // v81
    public final void clear() {
    }

    @Override // re2
    public final void g() {
    }

    @Override // v81
    public final void s() {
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

    public vj2(eh4 eh4Var) {
        this.a = (byte) 2;
        this.b = eh4Var;
        this.c = f;
    }

    public vj2(Context context) {
        this.a = (byte) 21;
        sl4 sl4Var = new sl4((byte) 5);
        this.b = context.getApplicationContext();
        this.c = sl4Var;
    }

    public vj2(xcd xcdVar, bm2 bm2Var, ud3 ud3Var) {
        this.a = (byte) 26;
        this.b = xcdVar;
        this.c = ud3Var;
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

    public vj2(EditText editText) {
        this.a = (byte) 25;
        this.b = editText;
        b24 b24Var = new b24(editText);
        this.c = b24Var;
        editText.addTextChangedListener(b24Var);
        if (m04.b == null) {
            synchronized (m04.a) {
                if (m04.b == null) {
                    m04 m04Var = new m04();
                    try {
                        m04.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, m04.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    m04.b = m04Var;
                }
            }
        }
        editText.setEditableFactory(m04.b);
    }

    public vj2(tc3 tc3Var) {
        this.a = (byte) 22;
        this.b = tc3Var;
        this.c = new AtomicBoolean(false);
    }
}
