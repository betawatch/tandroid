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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class zy1 extends hu3 {
    public bb1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy1(ChatActivityEnterView chatActivityEnterView, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // hu3
    public final void E() {
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.B1();
        }
    }

    @Override // hu3
    public final void F() {
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        cv1 cv1Var = this.g2.E3;
        Utilities.e.c(new qn1(this, uri, gl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), cv1Var != null && cv1Var.y()), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var == null || cv1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        rp6 rp6Var = (rp6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            gl.u1(this);
            gl.e3(new xy1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.q0().T1(null, cv1Var, chatActivityEnterView.K4);
            PhotoViewer.q0().o1(arrayList, 0, 2, false, new yy1(this, rp6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(hk4 hk4Var, boolean z, int i, int i2) {
        y57 threadMessage;
        y57 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        x77 x77Var = chatActivityEnterView.M0;
        if (x77Var != null) {
            x77Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && cv1Var != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        hr5 hr5Var = (hr5) hk4Var.b;
        boolean hasMimeType = hr5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = hr5Var.e();
            long j = chatActivityEnterView.F3;
            y57 y57Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            eaa.S(k5Var, null, null, e, null, "image/gif", j, y57Var, threadMessage2, null, chatActivityEnterView.K3, z, hk4Var, cv1Var != null ? cv1Var.W6() : null);
        } else {
            Uri e2 = hr5Var.e();
            long j2 = chatActivityEnterView.F3;
            y57 y57Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            eaa.X(k5Var, e2, j2, y57Var2, threadMessage, hk4Var, null, z, 0, cv1Var != null ? cv1Var.W6() : null);
        }
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.x(null, true, i, i2, 0L);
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
    public final kqb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null) {
            cv1Var.extendActionMode(menu);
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
            int i = ChatActivityEnterView.X7;
            if ((chatActivityEnterView.Q2 != null) || chatActivityEnterView.T7) {
                cv3.b(editorInfo, null);
            } else {
                cv3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return qse.a(onCreateInputConnection, editorInfo, new td1((Object) this, (byte) 14));
        } catch (Throwable th) {
            yc4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // hu3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            chatActivityEnterView.d2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.k2(chatActivityEnterView.U > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.T = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.J();
        }
    }

    @Override // lu3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        gv5 gv5Var;
        wx1 wx1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.w();
        }
        ww1 ww1Var = chatActivityEnterView.R0;
        if (ww1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (wx1Var = chatActivityEnterView.F0) == null || wx1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (ww1Var.x != z) {
                ww1Var.x = z;
                ww1Var.invalidate();
            }
            if (z || (gv5Var = chatActivityEnterView.x7) == null) {
                return;
            }
            gv5Var.v();
            chatActivityEnterView.x7 = null;
        }
    }

    @Override // hu3, android.widget.EditText, android.widget.TextView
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
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
                bb1 bb1Var = this.f2;
                if (bb1Var == null) {
                    bb1Var = new bb1(this);
                    this.f2 = bb1Var;
                    bb1Var.h = new Runnable(this) { // from class: wy1
                        public final /* synthetic */ zy1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            zy1 zy1Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = zy1Var.g2;
                                    int i = ChatActivityEnterView.X7;
                                    chatActivityEnterView2.j2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = zy1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                bb1Var.i = false;
                bb1Var.c = 0;
                bb1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.i2(gl.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.p1();
                    return true;
                }
                chatActivityEnterView.a2(false, true, false, true);
                chatActivityEnterView.a4 = true;
                gl.e3(new Runnable(this) { // from class: wy1
                    public final /* synthetic */ zy1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        zy1 zy1Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = zy1Var.g2;
                                int i = ChatActivityEnterView.X7;
                                chatActivityEnterView2.j2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = zy1Var.g2;
                                chatActivityEnterView3.a4 = false;
                                chatActivityEnterView3.p1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (chatActivityEnterView.A0 || chatActivityEnterView.T0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = gl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // lu3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        jpa jpaVar = this.g2.b2;
        if (jpaVar.getForeground() != null) {
            jpaVar.invalidateDrawable(jpaVar.getForeground());
        }
    }
}
