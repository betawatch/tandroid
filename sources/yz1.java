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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class yz1 extends zv3 {
    public zb1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // zv3
    public final void F() {
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.B1();
        }
    }

    @Override // zv3
    public final void G() {
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.e();
        }
    }

    public final void K(Uri uri, String str) {
        bw1 bw1Var = this.g2.E3;
        Utilities.e.c(new po1(this, uri, ol.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), bw1Var != null && bw1Var.y()), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var == null || bw1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        ks6 ks6Var = (ks6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            ol.u1(this);
            ol.e3(new wz1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, bw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new xz1(this, ks6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(bo4 bo4Var, boolean z, int i, int i2) {
        s87 threadMessage;
        s87 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        sa7 sa7Var = chatActivityEnterView.M0;
        if (sa7Var != null) {
            sa7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && bw1Var != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        bu5 bu5Var = (bu5) bo4Var.b;
        boolean hasMimeType = bu5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = bu5Var.f();
            long j = chatActivityEnterView.F3;
            s87 s87Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            cda.S(k5Var, null, null, f, null, "image/gif", j, s87Var, threadMessage2, null, chatActivityEnterView.K3, z, bo4Var, bw1Var != null ? bw1Var.X6() : null);
        } else {
            Uri f2 = bu5Var.f();
            long j2 = chatActivityEnterView.F3;
            s87 s87Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            cda.X(k5Var, f2, j2, s87Var2, threadMessage, bo4Var, null, z, 0, bw1Var != null ? bw1Var.X6() : null);
        }
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, i, i2, 0L);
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
    public final rtb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            bw1Var.extendActionMode(menu);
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
            int i = ChatActivityEnterView.Y7;
            if ((chatActivityEnterView.Q2 != null) || chatActivityEnterView.U7) {
                ww3.b(editorInfo, null);
            } else {
                ww3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return owe.a(onCreateInputConnection, editorInfo, new re1((Object) this, (byte) 14));
        } catch (Throwable th) {
            ue4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // zv3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.I();
        }
    }

    @Override // dw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        by5 by5Var;
        vy1 vy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.t();
        }
        vx1 vx1Var = chatActivityEnterView.R0;
        if (vx1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (vy1Var = chatActivityEnterView.F0) == null || vy1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (vx1Var.x != z) {
                vx1Var.x = z;
                vx1Var.invalidate();
            }
            if (z || (by5Var = chatActivityEnterView.y7) == null) {
                return;
            }
            by5Var.v();
            chatActivityEnterView.y7 = null;
        }
    }

    @Override // zv3, android.widget.EditText, android.widget.TextView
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
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
                zb1 zb1Var = this.f2;
                if (zb1Var == null) {
                    zb1Var = new zb1(this);
                    this.f2 = zb1Var;
                    zb1Var.h = new Runnable(this) { // from class: vz1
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
                                    ChatActivityEnterView chatActivityEnterView2 = yz1Var.g2;
                                    int i = ChatActivityEnterView.Y7;
                                    chatActivityEnterView2.j2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                zb1Var.i = false;
                zb1Var.c = 0;
                zb1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.i2(ol.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.p1();
                    return true;
                }
                chatActivityEnterView.a2(false, true, false, true);
                chatActivityEnterView.a4 = true;
                ol.e3(new Runnable(this) { // from class: vz1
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
                                ChatActivityEnterView chatActivityEnterView2 = yz1Var.g2;
                                int i = ChatActivityEnterView.Y7;
                                chatActivityEnterView2.j2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = yz1Var.g2;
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
                ue4.g(e, true);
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
        rect.bottom = ol.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // dw3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        osa osaVar = this.g2.b2;
        if (osaVar.getForeground() != null) {
            osaVar.invalidateDrawable(osaVar.getForeground());
        }
    }
}
