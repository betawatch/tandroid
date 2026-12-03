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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class zz1 extends aw3 {
    public ac1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar) {
        super(context, stbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // aw3
    public final void F() {
        a02 a02Var = this.g2.O3;
        if (a02Var != null) {
            a02Var.B1();
        }
    }

    @Override // aw3
    public final void G() {
        a02 a02Var = this.g2.O3;
        if (a02Var != null) {
            a02Var.e();
        }
    }

    public final void K(Uri uri, String str) {
        cw1 cw1Var = this.g2.E3;
        Utilities.e.b(new ko1((Object) this, (Object) uri, (Object) pl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), cw1Var != null && cw1Var.y()), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var == null || cw1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        ms6 ms6Var = (ms6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            pl.v1(this);
            pl.f3(new xz1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, cw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new yz1(this, ms6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(do4 do4Var, boolean z, int i, int i2) {
        u87 threadMessage;
        u87 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cw1 cw1Var = chatActivityEnterView.E3;
        ua7 ua7Var = chatActivityEnterView.M0;
        if (ua7Var != null) {
            ua7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        rv1 rv1Var = chatActivityEnterView.K3;
        if (rv1Var != null && cw1Var != null && rv1Var.f) {
            cw1Var.tc();
            return;
        }
        du5 du5Var = (du5) do4Var.b;
        boolean hasMimeType = du5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = du5Var.f();
            long j = chatActivityEnterView.F3;
            u87 u87Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            dda.S(k5Var, null, null, f, null, "image/gif", j, u87Var, threadMessage2, null, chatActivityEnterView.K3, z, do4Var, cw1Var != null ? cw1Var.X6() : null);
        } else {
            Uri f2 = du5Var.f();
            long j2 = chatActivityEnterView.F3;
            u87 u87Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            dda.X(k5Var, f2, j2, u87Var2, threadMessage, do4Var, null, z, 0, cw1Var != null ? cw1Var.X6() : null);
        }
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.w(null, true, i, i2, 0L);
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
    public final stb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null) {
            cw1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.E0(menu);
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
            int i = ChatActivityEnterView.Y7;
            if ((chatActivityEnterView.Q2 != null) || chatActivityEnterView.U7) {
                xw3.b(editorInfo, null);
            } else {
                xw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return owe.a(onCreateInputConnection, editorInfo, new se1((Object) this, (byte) 14));
        } catch (Throwable th) {
            ve4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // aw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            chatActivityEnterView.c2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.j2(chatActivityEnterView.U > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.T = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a02 a02Var = this.g2.O3;
        if (a02Var != null) {
            a02Var.I();
        }
    }

    @Override // ew3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        dy5 dy5Var;
        wy1 wy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.t();
        }
        wx1 wx1Var = chatActivityEnterView.R0;
        if (wx1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (wy1Var = chatActivityEnterView.F0) == null || wy1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (wx1Var.x != z) {
                wx1Var.x = z;
                wx1Var.invalidate();
            }
            if (z || (dy5Var = chatActivityEnterView.y7) == null) {
                return;
            }
            dy5Var.v();
            chatActivityEnterView.y7 = null;
        }
    }

    @Override // aw3, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.g2;
            chatActivityEnterView.M2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.Q2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        final byte b = 0;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.S0()) {
                ac1 ac1Var = this.f2;
                if (ac1Var == null) {
                    ac1Var = new ac1(this);
                    this.f2 = ac1Var;
                    ac1Var.h = new Runnable(this) { // from class: wz1
                        public final /* synthetic */ zz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            zz1 zz1Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = zz1Var.g2;
                                    int i = ChatActivityEnterView.Y7;
                                    chatActivityEnterView2.i2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = zz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                ac1Var.i = false;
                ac1Var.c = 0;
                ac1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.T0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.h2(pl.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.o1();
                    return true;
                }
                chatActivityEnterView.Z1(false, true, false, true);
                chatActivityEnterView.a4 = true;
                pl.f3(new Runnable(this) { // from class: wz1
                    public final /* synthetic */ zz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        zz1 zz1Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = zz1Var.g2;
                                int i = ChatActivityEnterView.Y7;
                                chatActivityEnterView2.i2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = zz1Var.g2;
                                chatActivityEnterView3.a4 = false;
                                chatActivityEnterView3.o1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (chatActivityEnterView.A0 || chatActivityEnterView.S0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = pl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // ew3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        psa psaVar = this.g2.b2;
        if (psaVar.getForeground() != null) {
            psaVar.invalidateDrawable(psaVar.getForeground());
        }
    }
}
