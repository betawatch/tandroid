// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class wz1 extends gv3 {
    public bc1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz1(ChatActivityEnterView chatActivityEnterView, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // gv3
    public final void E() {
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.B1();
        }
    }

    @Override // gv3
    public final void F() {
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        zv1 zv1Var = this.g2.E3;
        Utilities.e.c(new oo1(this, uri, hm.q0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), zv1Var != null && zv1Var.x()), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var == null || zv1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        lq6 lq6Var = (lq6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            hm.t1(this);
            hm.d3(new uz1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, zv1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new vz1(this, lq6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(dj4 dj4Var, boolean z, int i, int i2) {
        s67 threadMessage;
        s67 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        r87 r87Var = chatActivityEnterView.M0;
        if (r87Var != null) {
            r87Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.vc();
            return;
        }
        ds5 ds5Var = (ds5) dj4Var.b;
        boolean hasMimeType = ds5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ds5Var.e();
            long j = chatActivityEnterView.F3;
            s67 s67Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            jaa.S(k5Var, null, null, e, null, "image/gif", j, s67Var, threadMessage2, null, chatActivityEnterView.K3, z, dj4Var, zv1Var != null ? zv1Var.X6() : null);
        } else {
            Uri e2 = ds5Var.e();
            long j2 = chatActivityEnterView.F3;
            s67 s67Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            jaa.X(k5Var, e2, j2, s67Var2, threadMessage, dj4Var, null, z, 0, zv1Var != null ? zv1Var.X6() : null);
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.w(null, true, i, i2, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        boolean z = false;
        if (this.g2.b0) {
            return false;
        }
        if (keyEvent.getAction() == 0 && keyEvent.isCtrlPressed() && !keyEvent.isAltPressed()) {
            int i2 = 4;
            if (keyEvent.isShiftPressed()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            i = 8;
                        }
                        i = 0;
                    } else {
                        i = 256;
                    }
                    if (!z) {
                    }
                    if (z) {
                    }
                }
                i = 4;
                if (!z) {
                }
                if (z) {
                }
            } else {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 != 30) {
                    if (keyCode2 != 33) {
                        if (keyCode2 == 37) {
                            i = 2;
                        } else if (keyCode2 != 39) {
                            if (keyCode2 == 49) {
                                i = 16;
                            }
                            i = 0;
                        } else {
                            i = 0;
                            z = true;
                        }
                    }
                    i = 4;
                } else {
                    i = 1;
                }
                if ((!z || i != 0) && getSelectionStart() != getSelectionEnd()) {
                    if (z) {
                        D(null);
                        return true;
                    }
                    if (getText() != null) {
                        int selectionStart = getSelectionStart();
                        int selectionEnd = getSelectionEnd();
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            if (selectionStart > selectionEnd) {
                                selectionEnd = selectionStart;
                                selectionStart = selectionEnd;
                            }
                            if (selectionStart < selectionEnd) {
                                if ((c(selectionStart, selectionEnd) & i) == 0) {
                                    if (i == 4) {
                                        i2 = 49435;
                                    } else if (i == 16384) {
                                        i2 = 32772;
                                    } else if (i == 32768) {
                                        i2 = 16388;
                                    }
                                    b(i2, selectionStart, selectionEnd);
                                    a(i, selectionStart, selectionEnd);
                                    return true;
                                }
                                b(i, selectionStart, selectionEnd);
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final wqb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            zv1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.F0(menu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            int i = ChatActivityEnterView.f8;
            if ((chatActivityEnterView.Q2 != null) || chatActivityEnterView.b8) {
                yv3.b(editorInfo, null);
            } else {
                yv3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return dte.a(onCreateInputConnection, editorInfo, new yc1((Object) this, (byte) 16));
        } catch (Throwable th) {
            fd4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // gv3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            chatActivityEnterView.f2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.m2(chatActivityEnterView.U > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.T = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.I();
        }
    }

    @Override // kv3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        bw5 bw5Var;
        ty1 ty1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.v();
        }
        ux1 ux1Var = chatActivityEnterView.R0;
        if (ux1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (ty1Var = chatActivityEnterView.F0) == null || ty1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (ux1Var.x != z) {
                ux1Var.x = z;
                ux1Var.invalidate();
            }
            if (z || (bw5Var = chatActivityEnterView.F7) == null) {
                return;
            }
            bw5Var.u();
            chatActivityEnterView.F7 = null;
        }
    }

    @Override // gv3, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.g2;
            chatActivityEnterView.M2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.Q2 == null) {
                J(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        final byte b = 0;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.U0()) {
                bc1 bc1Var = this.f2;
                if (bc1Var == null) {
                    bc1Var = new bc1(this);
                    this.f2 = bc1Var;
                    bc1Var.h = new Runnable(this) { // from class: tz1
                        public final /* synthetic */ wz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            wz1 wz1Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = wz1Var.g2;
                                    int i = ChatActivityEnterView.f8;
                                    chatActivityEnterView2.l2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = wz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.r1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.V0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.k2(hm.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.r1();
                    return true;
                }
                chatActivityEnterView.c2(false, true, false, true);
                chatActivityEnterView.a4 = true;
                hm.d3(new Runnable(this) { // from class: tz1
                    public final /* synthetic */ wz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        wz1 wz1Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = wz1Var.g2;
                                int i = ChatActivityEnterView.f8;
                                chatActivityEnterView2.l2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = wz1Var.g2;
                                chatActivityEnterView3.a4 = false;
                                chatActivityEnterView3.r1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (chatActivityEnterView.A0 || chatActivityEnterView.U0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = hm.L(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // kv3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        rpa rpaVar = this.g2.b2;
        if (rpaVar.getForeground() != null) {
            rpaVar.invalidateDrawable(rpaVar.getForeground());
        }
    }
}
