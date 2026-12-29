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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class yz1 extends ox3 {
    public qc1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar) {
        super(context, uleVar);
        this.j2 = chatActivityEnterView;
    }

    @Override // ox3
    public final void F() {
        zz1 zz1Var = this.j2.R3;
        if (zz1Var != null) {
            zz1Var.O0();
        }
    }

    @Override // ox3
    public final void G() {
        zz1 zz1Var = this.j2.R3;
        if (zz1Var != null) {
            zz1Var.b();
        }
    }

    public final void K(Uri uri, String str) {
        yv1 yv1Var = this.j2.H3;
        Utilities.e.b(new ip1((Object) this, (Object) uri, (Object) nm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), yv1Var != null && yv1Var.C()), (byte) 10));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var == null || yv1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        bw6 bw6Var = (bw6) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            nm.x1(this);
            nm.i3(new wz1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.s0().U1(null, yv1Var, chatActivityEnterView.N4);
            PhotoViewer.s0().p1(arrayList, 0, 2, false, new xz1(this, bw6Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(nk4 nk4Var, boolean z, int i, int i2) {
        dc7 threadMessage;
        dc7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        be7 be7Var = chatActivityEnterView.P0;
        if (be7Var != null) {
            be7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && yv1Var != null && pv1Var.f) {
            yv1Var.Lc();
            return;
        }
        ax5 ax5Var = (ax5) nk4Var.a;
        boolean hasMimeType = ax5Var.getDescription().hasMimeType("image/gif");
        j5 j5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri a = ax5Var.a();
            long j = chatActivityEnterView.I3;
            dc7 dc7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            oha.S(j5Var, null, null, a, null, "image/gif", j, dc7Var, threadMessage2, null, chatActivityEnterView.N3, z, nk4Var, yv1Var != null ? yv1Var.h7() : null);
        } else {
            Uri a2 = ax5Var.a();
            long j2 = chatActivityEnterView.I3;
            dc7 dc7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            oha.X(j5Var, a2, j2, dc7Var2, threadMessage, nk4Var, null, z, 0, yv1Var != null ? yv1Var.h7() : null);
        }
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.o(null, true, i, i2, 0L);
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
        if (this.j2.e0) {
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
                        E(null);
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
    public final ule getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            yv1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if ((chatActivityEnterView.T2 != null) || chatActivityEnterView.o9) {
                py3.b(editorInfo, null);
            } else {
                py3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return bsh.a(onCreateInputConnection, editorInfo, new md1((Object) this, (byte) 15));
        } catch (Throwable th) {
            ug4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // ox3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.j2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.q2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        zz1 zz1Var = this.j2.R3;
        if (zz1Var != null) {
            zz1Var.B();
        }
    }

    @Override // sx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        h16 h16Var;
        vy1 vy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.m();
        }
        vx1 vx1Var = chatActivityEnterView.U0;
        if (vx1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (vy1Var = chatActivityEnterView.I0) == null || vy1Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (vx1Var.x != z) {
                vx1Var.x = z;
                vx1Var.invalidate();
            }
            if (z || (h16Var = chatActivityEnterView.Q8) == null) {
                return;
            }
            h16Var.v();
            chatActivityEnterView.Q8 = null;
        }
    }

    @Override // ox3, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        final byte b = 0;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                qc1 qc1Var = this.i2;
                if (qc1Var == null) {
                    qc1Var = new qc1(this);
                    this.i2 = qc1Var;
                    qc1Var.h = new Runnable(this) { // from class: vz1
                        public final /* synthetic */ yz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            yz1 yz1Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = yz1Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                qc1Var.i = false;
                qc1Var.c = 0;
                qc1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.o2(nm.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.v1();
                    return true;
                }
                chatActivityEnterView.g2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                nm.i3(new Runnable(this) { // from class: vz1
                    public final /* synthetic */ yz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        yz1 yz1Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = yz1Var.j2;
                                float f = ChatActivityEnterView.s9;
                                chatActivityEnterView2.p2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = yz1Var.j2;
                                chatActivityEnterView3.d4 = false;
                                chatActivityEnterView3.v1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.Y0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = nm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // sx3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        uwa uwaVar = this.j2.e2;
        if (uwaVar.getForeground() != null) {
            uwaVar.invalidateDrawable(uwaVar.getForeground());
        }
    }
}
