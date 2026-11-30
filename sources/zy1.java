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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class zy1 extends lu3 {
    public bb1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy1(ChatActivityEnterView chatActivityEnterView, Context context, trb trbVar) {
        super(context, trbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // lu3
    public final void E() {
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.B1();
        }
    }

    @Override // lu3
    public final void F() {
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        cv1 cv1Var = this.g2.E3;
        Utilities.e.c(new qn1(this, uri, hl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), cv1Var != null && cv1Var.x()), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var == null || cv1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        uq6 uq6Var = (uq6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            hl.u1(this);
            hl.e3(new xy1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, cv1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new yy1(this, uq6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(bj4 bj4Var, boolean z, int i, int i2) {
        a77 threadMessage;
        a77 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        z87 z87Var = chatActivityEnterView.M0;
        if (z87Var != null) {
            z87Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && cv1Var != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        ls5 ls5Var = (ls5) bj4Var.b;
        boolean hasMimeType = ls5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ls5Var.e();
            long j = chatActivityEnterView.F3;
            a77 a77Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            kba.S(k5Var, null, null, e, null, "image/gif", j, a77Var, threadMessage2, null, chatActivityEnterView.K3, z, bj4Var, cv1Var != null ? cv1Var.W6() : null);
        } else {
            Uri e2 = ls5Var.e();
            long j2 = chatActivityEnterView.F3;
            a77 a77Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            kba.X(k5Var, e2, j2, a77Var2, threadMessage, bj4Var, null, z, 0, cv1Var != null ? cv1Var.W6() : null);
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
    public final trb getResourcesProvider() {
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
                fv3.b(editorInfo, null);
            } else {
                fv3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return nue.a(onCreateInputConnection, editorInfo, new ce1((Object) this, (byte) 13));
        } catch (Throwable th) {
            ed4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // lu3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // pu3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        jw5 jw5Var;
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
            if (z || (jw5Var = chatActivityEnterView.x7) == null) {
                return;
            }
            jw5Var.v();
            chatActivityEnterView.x7 = null;
        }
    }

    @Override // lu3, android.widget.EditText, android.widget.TextView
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
                RectF rectF = hl.P;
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
                chatActivityEnterView.i2(hl.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.p1();
                    return true;
                }
                chatActivityEnterView.a2(false, true, false, true);
                chatActivityEnterView.a4 = true;
                hl.e3(new Runnable(this) { // from class: wy1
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
                ed4.g(e, true);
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
        rect.bottom = hl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // pu3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        rqa rqaVar = this.g2.b2;
        if (rqaVar.getForeground() != null) {
            rqaVar.invalidateDrawable(rqaVar.getForeground());
        }
    }
}
