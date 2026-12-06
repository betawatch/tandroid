// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ww extends qj8 {
    public final int[] a = new int[2];
    public final List b;
    public final /* synthetic */ o c;

    public ww(o oVar, List list) {
        this.c = oVar;
        this.b = list;
    }

    @Override // qj8, wj8
    public final void C() {
        this.c.k();
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (i < 0) {
            return null;
        }
        List list = this.b;
        if (i >= list.size()) {
            return null;
        }
        o oVar = this.c;
        zw zwVar = oVar.v0[0].b;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) list.get(i);
        int[] iArr = this.a;
        ImageReceiver e0 = e0(zwVar, pageBlock, iArr);
        if (e0 == null) {
            return null;
        }
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = oVar.v0[0].b;
        xj8Var.a = e0;
        xj8Var.e = e0.p();
        xj8Var.h = e0.z();
        xj8Var.j = oVar.K0;
        return xj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049 A[EDGE_INSN: B:46:0x0049->B:14:0x0049 BREAK  A[LOOP:0: B:7:0x0034->B:44:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // qj8, wj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(int i) {
        TL_iv.PageBlock pageBlock;
        inc incVar;
        TextureView textureView;
        qm6 qm6Var;
        int i2;
        int childCount;
        qw qwVar;
        Bitmap bitmap;
        qw qwVar2;
        Bitmap bitmap2;
        pw pwVar = null;
        if (i >= 0) {
            List list = this.b;
            if (i < list.size()) {
                pageBlock = (TL_iv.PageBlock) list.get(i);
                incVar = PhotoViewer.r0().G2;
                textureView = PhotoViewer.r0().C2;
                SurfaceView surfaceView = PhotoViewer.r0().D2;
                o oVar = this.c;
                m[] mVarArr = oVar.v0;
                qm6Var = oVar.E;
                i2 = 0;
                zw zwVar = mVarArr[0].b;
                childCount = zwVar.getChildCount();
                while (true) {
                    if (i2 < childCount) {
                        break;
                    }
                    View childAt = zwVar.getChildAt(i2);
                    if (childAt instanceof pw) {
                        pw pwVar2 = (pw) childAt;
                        if (pwVar2.M == pageBlock) {
                            pwVar = pwVar2;
                            break;
                        }
                    }
                    i2++;
                }
                if (pwVar != null && incVar != null && textureView != null) {
                    long j = pwVar.M.video_id;
                    qw qwVar3 = new qw();
                    qwVar3.a = incVar.S();
                    if (textureView.getSurfaceTexture() != null) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            Surface surface = new Surface(textureView.getSurfaceTexture());
                            Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                            ul.y0(surface, createBitmap);
                            surface.release();
                            qwVar3.b = createBitmap;
                        } else {
                            qwVar3.b = textureView.getBitmap();
                        }
                    }
                    pwVar.c(qwVar3);
                    qm6Var.k(j, qwVar3);
                    pwVar.n.setAlpha(0.0f);
                    qwVar2 = pwVar.N;
                    if (qwVar2 != null && (bitmap2 = qwVar2.b) != null) {
                        pwVar.e.f0(bitmap2);
                    }
                }
                if (pwVar != null && incVar != null && surfaceView != null) {
                    long j2 = pwVar.M.video_id;
                    qw qwVar4 = new qw();
                    qwVar4.a = incVar.S();
                    if (Build.VERSION.SDK_INT >= 24) {
                        Bitmap createBitmap2 = Bitmap.createBitmap(surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                        ul.z0(surfaceView, createBitmap2);
                        qwVar4.b = createBitmap2;
                    }
                    pwVar.c(qwVar4);
                    qm6Var.k(j2, qwVar4);
                    pwVar.n.setAlpha(0.0f);
                    qwVar = pwVar.N;
                    if (qwVar != null && (bitmap = qwVar.b) != null) {
                        pwVar.e.f0(bitmap);
                    }
                }
                oVar.k();
            }
        }
        pageBlock = null;
        incVar = PhotoViewer.r0().G2;
        textureView = PhotoViewer.r0().C2;
        SurfaceView surfaceView2 = PhotoViewer.r0().D2;
        o oVar2 = this.c;
        m[] mVarArr2 = oVar2.v0;
        qm6Var = oVar2.E;
        i2 = 0;
        zw zwVar2 = mVarArr2[0].b;
        childCount = zwVar2.getChildCount();
        while (true) {
            if (i2 < childCount) {
            }
            i2++;
        }
        if (pwVar != null) {
            long j3 = pwVar.M.video_id;
            qw qwVar32 = new qw();
            qwVar32.a = incVar.S();
            if (textureView.getSurfaceTexture() != null) {
            }
            pwVar.c(qwVar32);
            qm6Var.k(j3, qwVar32);
            pwVar.n.setAlpha(0.0f);
            qwVar2 = pwVar.N;
            if (qwVar2 != null) {
                pwVar.e.f0(bitmap2);
            }
        }
        if (pwVar != null) {
            long j22 = pwVar.M.video_id;
            qw qwVar42 = new qw();
            qwVar42.a = incVar.S();
            if (Build.VERSION.SDK_INT >= 24) {
            }
            pwVar.c(qwVar42);
            qm6Var.k(j22, qwVar42);
            pwVar.n.setAlpha(0.0f);
            qwVar = pwVar.N;
            if (qwVar != null) {
                pwVar.e.f0(bitmap);
            }
        }
        oVar2.k();
    }

    public final ImageReceiver e0(ViewGroup viewGroup, TL_iv.PageBlock pageBlock, int[] iArr) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageReceiver f0 = f0(viewGroup.getChildAt(i), pageBlock, iArr);
            if (f0 != null) {
                return f0;
            }
        }
        return null;
    }

    public final ImageReceiver f0(View view, TL_iv.PageBlock pageBlock, int[] iArr) {
        md9 md9Var;
        ImageReceiver f0;
        ImageReceiver f02;
        VideoPlayerHolderBase videoPlayerHolderBase;
        if (view instanceof uv) {
            uv uvVar = (uv) view;
            if (uvVar.O != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            return uvVar.e;
        }
        if (view instanceof pw) {
            pw pwVar = (pw) view;
            ImageReceiver imageReceiver = pwVar.e;
            TextureView textureView = pwVar.n;
            if (pwVar.M != pageBlock) {
                return null;
            }
            view.getLocationInWindow(iArr);
            o oVar = this.c;
            if (pwVar == oVar.y && (videoPlayerHolderBase = oVar.x) != null && videoPlayerHolderBase.firstFrameRendered && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView.getMeasuredWidth(), textureView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    ul.y0(surface, createBitmap);
                    surface.release();
                    imageReceiver.f0(createBitmap);
                } else {
                    imageReceiver.f0(textureView.getBitmap());
                }
                textureView.setAlpha(0.0f);
            }
            return imageReceiver;
        }
        if (view instanceof ev) {
            ImageReceiver e0 = e0(((ev) view).a, pageBlock, iArr);
            if (e0 != null) {
                return e0;
            }
            return null;
        }
        if (view instanceof hw) {
            ImageReceiver e02 = e0(((hw) view).b, pageBlock, iArr);
            if (e02 != null) {
                return e02;
            }
            return null;
        }
        if (view instanceof pv) {
            md9 md9Var2 = ((pv) view).d;
            if (md9Var2 == null || (f02 = f0(md9Var2.a, pageBlock, iArr)) == null) {
                return null;
            }
            return f02;
        }
        if (!(view instanceof sv) || (md9Var = ((sv) view).d) == null || (f0 = f0(md9Var.a, pageBlock, iArr)) == null) {
            return null;
        }
        return f0;
    }
}
